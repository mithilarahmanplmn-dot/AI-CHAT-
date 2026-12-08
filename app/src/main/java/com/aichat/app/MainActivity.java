package com.aichat.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(9, 7, 18);
    private final int CARD = Color.rgb(25, 17, 39);
    private final int PURPLE = Color.rgb(145, 75, 255);
    private final int VIOLET = Color.rgb(190, 105, 255);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.rgb(165, 155, 180);

    private LinearLayout root;
    private EditText prompt;
    private LinearLayout messages;
    private ScrollView chatScroll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);

        createHome();
    }

    private int dp(float value) {
        return (int) (value * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable background(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(radius));
        return bg;
    }

    private GradientDrawable gradient() {
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.rgb(91, 39, 170),
                        Color.rgb(48, 23, 91),
                        Color.rgb(29, 17, 48)
                });
        bg.setCornerRadius(dp(24));
        return bg;
    }

    private TextView label(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        return t;
    }

    private void space(int height) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private void spaceIn(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v,
                new LinearLayout.LayoutParams(1, dp(height)));
    }

    private LinearLayout horizontal() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        return row;
    }

    private void createHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(15), dp(18), dp(20));
        root.setBackgroundColor(BG);

        scroll.addView(root);
        setContentView(scroll);

        LinearLayout header = horizontal();

        TextView logo = label("✦ AI Chat", 25, VIOLET);
        logo.setTypeface(null, Typeface.BOLD);
        header.addView(logo,
                new LinearLayout.LayoutParams(0, dp(52), 1));

        TextView profile = label("◉", 25, WHITE);
        profile.setGravity(Gravity.CENTER);
        profile.setBackground(background(CARD, 30));
        header.addView(profile,
                new LinearLayout.LayoutParams(dp(45), dp(45)));

        root.addView(header);
        space(30);

        TextView greeting = label("Hello, Welcome Back!", 15, GRAY);
        root.addView(greeting);
        space(5);

        TextView title = label("What can I help you", 29, WHITE);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView title2 = label("with today? ✨", 29, VIOLET);
        title2.setTypeface(null, Typeface.BOLD);
        root.addView(title2);

        space(23);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(20), dp(20), dp(20), dp(20));
        hero.setBackground(gradient());

        TextView badge = label("✦  YOUR AI ASSISTANT", 11, WHITE);
        badge.setTypeface(null, Typeface.BOLD);
        hero.addView(badge);

        spaceIn(hero, 15);

        TextView heroTitle = label(
                "Imagine. Create.\nExplore More.", 26, WHITE);
        heroTitle.setTypeface(null, Typeface.BOLD);
        hero.addView(heroTitle);

        spaceIn(hero, 10);

        TextView heroDesc = label(
                "Your intelligent assistant is ready\n" +
                "to help you with anything.",
                14, Color.rgb(225, 210, 255));
        hero.addView(heroDesc);

        spaceIn(hero, 18);

        TextView newChat = label("＋   Start New Chat", 15, WHITE);
        newChat.setGravity(Gravity.CENTER);
        newChat.setTypeface(null, Typeface.BOLD);
        newChat.setPadding(dp(15), dp(13), dp(15), dp(13));
        newChat.setBackground(background(
                Color.rgb(125, 68, 225), 15));
        newChat.setOnClickListener(v -> createChat(""));

        hero.addView(newChat);
        root.addView(hero);

        space(27);

        LinearLayout section = horizontal();

        TextView toolsTitle = label("Explore AI Tools", 20, WHITE);
        toolsTitle.setTypeface(null, Typeface.BOLD);
        section.addView(toolsTitle,
                new LinearLayout.LayoutParams(0, -2, 1));

        section.addView(label("View All  ›", 13, VIOLET));
        root.addView(section);

        space(14);

        addToolRow("✍", "Writing", "Create amazing content",
                "💻", "Coding", "Programming assistant");

        addToolRow("🌐", "Translate", "Translate languages",
                "📚", "Learning", "Learn something new");

        addToolRow("🖼", "Image AI", "Understand pictures",
                "📄", "Documents", "Analyze your files");

        space(25);

        TextView recent = label("Recent Conversations", 19, WHITE);
        recent.setTypeface(null, Typeface.BOLD);
        root.addView(recent);

        space(13);

        addRecent("✦", "Welcome to AI Chat",
                "Start your first conversation");

        addRecent("✦", "Your AI Assistant",
                "Ask me anything you want");

        space(25);

        LinearLayout promptBox = new LinearLayout(this);
        promptBox.setOrientation(LinearLayout.VERTICAL);
        promptBox.setPadding(dp(14), dp(10), dp(14), dp(10));
        promptBox.setBackground(background(CARD, 20));

        prompt = new EditText(this);
        prompt.setTextColor(WHITE);
        prompt.setHintTextColor(GRAY);
        prompt.setHint("Ask AI anything...");
        prompt.setTextSize(15);
        prompt.setSingleLine(false);
        prompt.setMinLines(1);
        prompt.setMaxLines(3);
        prompt.setBackgroundColor(Color.TRANSPARENT);

        promptBox.addView(prompt,
                new LinearLayout.LayoutParams(-1, dp(48)));

        LinearLayout actions = horizontal();

        TextView attach = label("＋", 25, VIOLET);
        actions.addView(attach,
                new LinearLayout.LayoutParams(dp(42), dp(42)));
        attach.setOnClickListener(v ->
                showMessage("File attachment will be added next."));

        TextView voice = label("🎙", 20, VIOLET);
        actions.addView(voice,
                new LinearLayout.LayoutParams(0, dp(42), 1));
        voice.setOnClickListener(v ->
                showMessage("Voice feature will be added next."));

        TextView send = label("➤", 22, WHITE);
        send.setGravity(Gravity.CENTER);
        send.setBackground(background(PURPLE, 30));
        actions.addView(send,
                new LinearLayout.LayoutParams(dp(43), dp(43)));

        promptBox.addView(actions);
        root.addView(promptBox);

        send.setOnClickListener(v -> {
            String message = prompt.getText().toString().trim();
            if (!message.isEmpty()) {
                prompt.setText("");
                createChat(message);
            }
        });

        space(15);

        LinearLayout nav = horizontal();
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(dp(5), dp(12), dp(5), dp(12));
        nav.setBackground(background(CARD, 18));

        String[] items = {
                "⌂\nHome", "✦\nExplore",
                "◷\nHistory", "⚙\nSettings"
        };

        for (int i = 0; i < items.length; i++) {
            final int index = i;
            TextView item = label(items[i], 13,
                    i == 0 ? VIOLET : GRAY);
            item.setGravity(Gravity.CENTER);

            nav.addView(item,
                    new LinearLayout.LayoutParams(0, dp(48), 1));

            item.setOnClickListener(v -> {
                if (index == 0) {
                    createHome();
                } else if (index == 2) {
                    createChat("");
                } else {
                    showMessage(items[index].replace("\n", " ")
                            + " will be added soon.");
                }
            });
        }

        root.addView(nav);
    }

    private void createChat(String firstMessage) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(15), dp(10), dp(15), dp(10));
        root.setBackgroundColor(BG);

        setContentView(root);

        // CHAT HEADER
        LinearLayout header = horizontal();
        header.setPadding(0, dp(5), 0, dp(12));

        TextView back = label("‹", 34, WHITE);
        back.setGravity(Gravity.CENTER);
        header.addView(back,
                new LinearLayout.LayoutParams(dp(42), dp(48)));
        back.setOnClickListener(v -> createHome());

        LinearLayout heading = new LinearLayout(this);
        heading.setOrientation(LinearLayout.VERTICAL);

        TextView name = label("✦ AI Chat", 19, VIOLET);
        name.setTypeface(null, Typeface.BOLD);
        heading.addView(name);

        TextView status = label("Your AI Assistant", 11, GRAY);
        heading.addView(status);

        header.addView(heading,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView newButton = label("＋", 25, WHITE);
        newButton.setGravity(Gravity.CENTER);
        newButton.setBackground(background(CARD, 25));
        header.addView(newButton,
                new LinearLayout.LayoutParams(dp(45), dp(45)));

        newButton.setOnClickListener(v -> createChat(""));

        root.addView(header);

        View line = new View(this);
        line.setBackgroundColor(Color.rgb(48, 37, 62));
        root.addView(line,
                new LinearLayout.LayoutParams(-1, dp(1)));

        // MESSAGE AREA
        chatScroll = new ScrollView(this);
        chatScroll.setFillViewport(true);
        chatScroll.setClipToPadding(false);
        chatScroll.setPadding(0, dp(12), 0, dp(12));

        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);

        chatScroll.addView(messages);
        root.addView(chatScroll,
                new LinearLayout.LayoutParams(
                        -1, 0, 1));

        if (firstMessage == null || firstMessage.isEmpty()) {
            addBubble("Hello! 👋", false);
            addBubble(
                    "Welcome to AI Chat. Ask me anything and " +
                    "let's explore together!",
                    false);
        } else {
            addBubble(firstMessage, true);
            addDemoReply();
        }

        // MESSAGE COMPOSER
        LinearLayout composer = new LinearLayout(this);
        composer.setOrientation(LinearLayout.VERTICAL);
        composer.setPadding(dp(12), dp(8), dp(12), dp(8));
        composer.setBackground(background(CARD, 20));

        LinearLayout inputRow = horizontal();

        EditText input = new EditText(this);
        input.setTextColor(WHITE);
        input.setHintTextColor(GRAY);
        input.setHint("Message AI...");
        input.setTextSize(15);
        input.setMinLines(1);
        input.setMaxLines(4);
        input.setBackgroundColor(Color.TRANSPARENT);
        input.setPadding(dp(5), dp(5), dp(5), dp(5));

        inputRow.addView(input,
                new LinearLayout.LayoutParams(0, -2, 1));

        TextView send = label("➤", 21, WHITE);
        send.setGravity(Gravity.CENTER);
        send.setBackground(background(PURPLE, 30));

        inputRow.addView(send,
                new LinearLayout.LayoutParams(dp(43), dp(43)));

        composer.addView(inputRow);

        TextView disclaimer = label(
                "AI responses are not connected yet",
                10, GRAY);
        disclaimer.setGravity(Gravity.CENTER);
        composer.addView(disclaimer);

        LinearLayout.LayoutParams composerParams =
                new LinearLayout.LayoutParams(-1, -2);
        composerParams.topMargin = dp(10);
        root.addView(composer, composerParams);

        send.setOnClickListener(v -> {
            String message = input.getText().toString().trim();

            if (message.isEmpty()) {
                showMessage("Write a message first.");
                return;
            }

            input.setText("");
            addBubble(message, true);
            addDemoReply();
        });
    }

    private void addBubble(String message, boolean user) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(user ? Gravity.RIGHT : Gravity.LEFT);
        row.setPadding(0, dp(5), 0, dp(5));

        TextView bubble = label(message, 15, WHITE);
        bubble.setGravity(Gravity.CENTER_VERTICAL);
        bubble.setPadding(dp(14), dp(11), dp(14), dp(11));
        bubble.setMaxWidth((int) (getResources()
                .getDisplayMetrics().widthPixels * 0.78f));

        if (user) {
            bubble.setBackground(background(
                    Color.rgb(104, 54, 185), 18));
        } else {
            bubble.setBackground(background(CARD, 18));
        }

        row.addView(bubble);

        messages.addView(row,
                new LinearLayout.LayoutParams(-1, -2));

        if (chatScroll != null) {
            chatScroll.post(() ->
                    chatScroll.fullScroll(View.FOCUS_DOWN));
        }
    }

    private void addDemoReply() {
        addBubble(
                "Thanks for your message! The real AI " +
                "backend will be connected in the next step.",
                false);
    }

    private void addToolRow(
            String icon1, String name1, String desc1,
            String icon2, String name2, String desc2) {

        LinearLayout row = horizontal();

        addTool(row, icon1, name1, desc1);

        View gap = new View(this);
        row.addView(gap,
                new LinearLayout.LayoutParams(dp(10), 1));

        addTool(row, icon2, name2, desc2);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(10);

        root.addView(row, params);
    }

    private void addTool(
            LinearLayout row,
            String icon, String name, String desc) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(13), dp(14), dp(8), dp(14));
        card.setBackground(background(CARD, 18));

        TextView symbol = label(icon, 24, VIOLET);
        card.addView(symbol);

        spaceIn(card, 8);

        TextView title = label(name, 16, WHITE);
        title.setTypeface(null, Typeface.BOLD);
        card.addView(title);

        spaceIn(card, 5);

        TextView description = label(desc, 11, GRAY);
        card.addView(description);

        row.addView(card,
                new LinearLayout.LayoutParams(0, dp(116), 1));

        card.setOnClickListener(v -> createChat(""));
    }

    private void addRecent(
            String icon, String title, String subtitle) {

        LinearLayout card = horizontal();
        card.setPadding(dp(13), dp(13), dp(13), dp(13));
        card.setBackground(background(CARD, 16));

        TextView symbol = label(icon, 22, VIOLET);
        card.addView(symbol,
                new LinearLayout.LayoutParams(dp(38), dp(38)));

        LinearLayout details = new LinearLayout(this);
        details.setOrientation(LinearLayout.VERTICAL);

        TextView name = label(title, 14, WHITE);
        name.setTypeface(null, Typeface.BOLD);
        details.addView(name);

        TextView desc = label(subtitle, 12, GRAY);
        details.addView(desc);

        card.addView(details);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(9);

        root.addView(card, params);
        card.setOnClickListener(v -> createChat(""));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message,
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        if (messages != null && root != null) {
            messages = null;
            chatScroll = null;
            createHome();
        } else {
            super.onBackPressed();
        }
    }
}
