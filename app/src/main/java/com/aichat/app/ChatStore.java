package com.aichat.app;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.UUID;

public class ChatStore {

    private static final String PREFS = "ai_chat_history";
    private static final String KEY_CHATS = "conversations";

    private final SharedPreferences preferences;

    public ChatStore(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static class Message {
        public String text;
        public boolean user;
        public long time;

        public Message(String text, boolean user, long time) {
            this.text = text;
            this.user = user;
            this.time = time;
        }
    }

    public static class Chat {
        public String id;
        public String title;
        public long updatedAt;
        public ArrayList<Message> messages = new ArrayList<>();

        public Chat(String id, String title, long updatedAt) {
            this.id = id;
            this.title = title;
            this.updatedAt = updatedAt;
        }
    }

    public synchronized ArrayList<Chat> getAll() {
        ArrayList<Chat> chats = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(
                    preferences.getString(KEY_CHATS, "[]"));

            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);

                Chat chat = new Chat(
                        object.optString("id"),
                        object.optString("title", "New Chat"),
                        object.optLong("updatedAt")
                );

                JSONArray messages = object.optJSONArray("messages");

                if (messages != null) {
                    for (int j = 0; j < messages.length(); j++) {
                        JSONObject item = messages.getJSONObject(j);

                        chat.messages.add(new Message(
                                item.optString("text"),
                                item.optBoolean("user"),
                                item.optLong("time")
                        ));
                    }
                }

                chats.add(chat);
            }

        } catch (Exception e) {
            chats.clear();
        }

        Collections.sort(chats, (a, b) ->
                Long.compare(b.updatedAt, a.updatedAt));

        return chats;
    }

    public synchronized String createChat() {
        String id = UUID.randomUUID().toString();
        Chat chat = new Chat(id, "New Chat",
                System.currentTimeMillis());

        ArrayList<Chat> chats = getAll();
        chats.add(chat);
        saveAll(chats);

        return id;
    }

    public synchronized boolean addMessage(
            String chatId, String text, boolean user) {

        if (chatId == null || text == null || text.trim().isEmpty()) {
            return false;
        }

        ArrayList<Chat> chats = getAll();

        for (Chat chat : chats) {
            if (chat.id.equals(chatId)) {
                chat.messages.add(new Message(
                        text.trim(), user, System.currentTimeMillis()));

                if (chat.messages.size() == 1 && user) {
                    chat.title = makeTitle(text);
                }

                chat.updatedAt = System.currentTimeMillis();
                saveAll(chats);
                return true;
            }
        }

        return false;
    }

    public synchronized boolean renameChat(
            String chatId, String newTitle) {

        if (chatId == null || newTitle == null ||
                newTitle.trim().isEmpty()) {
            return false;
        }

        ArrayList<Chat> chats = getAll();

        for (Chat chat : chats) {
            if (chat.id.equals(chatId)) {
                chat.title = newTitle.trim();
                chat.updatedAt = System.currentTimeMillis();
                saveAll(chats);
                return true;
            }
        }

        return false;
    }

    public synchronized boolean deleteChat(String chatId) {
        if (chatId == null) {
            return false;
        }

        ArrayList<Chat> chats = getAll();
        boolean removed = false;

        for (int i = chats.size() - 1; i >= 0; i--) {
            if (chatId.equals(chats.get(i).id)) {
                chats.remove(i);
                removed = true;
            }
        }

        if (removed) {
            saveAll(chats);
        }

        return removed;
    }

    public synchronized Chat getChat(String chatId) {
        if (chatId == null) {
            return null;
        }

        for (Chat chat : getAll()) {
            if (chatId.equals(chat.id)) {
                return chat;
            }
        }

        return null;
    }

    private String makeTitle(String text) {
        String title = text.trim().replace("\n", " ");

        if (title.length() > 35) {
            title = title.substring(0, 35) + "...";
        }

        return title;
    }

    private synchronized void saveAll(ArrayList<Chat> chats) {
        JSONArray array = new JSONArray();

        try {
            for (Chat chat : chats) {
                JSONObject object = new JSONObject();

                object.put("id", chat.id);
                object.put("title", chat.title);
                object.put("updatedAt", chat.updatedAt);

                JSONArray messages = new JSONArray();

                for (Message message : chat.messages) {
                    JSONObject item = new JSONObject();

                    item.put("text", message.text);
                    item.put("user", message.user);
                    item.put("time", message.time);

                    messages.put(item);
                }

                object.put("messages", messages);
                array.put(object);
            }

            preferences.edit()
                    .putString(KEY_CHATS, array.toString())
                    .apply();

        } catch (Exception ignored) {
            // Keep the app running if local storage fails.
        }
    }
}
