package com.aichat.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.view.View;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(2, 5, 22);
    private final int PANEL = Color.rgb(9, 19, 45);
    private final int BLUE = Color.rgb(0, 110, 255);
    private final int CYAN = Color.rgb(0, 225, 255);
    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        createHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private void createHome() {

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 20, 20, 20);
        root.setBackgroundColor(BG);

        scroll.addView(root);
        setContentView(scroll);

        // HEADER
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView logo = text("✦ AI Chat", 25, CYAN);
        logo.setTypeface(null, Typeface.BOLD);

        header.addView(logo, new LinearLayout.LayoutParams(
                0, -2, 1
        ));

        TextView menu = text("⋮", 30, Color.WHITE);
        header.addView(menu);

        root.addView(header);

        addSpace(35);

        // GREETING
        TextView welcome = text(
                "Hello! I'm AI Chat",
                29,
                Color.WHITE
        );
        welcome.setTypeface(null, Typeface.BOLD);
        root.addView(welcome);

        addSpace(8);

        TextView subtitle = text(
                "Your Smart AI Assistant",
                16,
                CYAN
        );
        root.addView(subtitle);

        addSpace(25);

        // WELCOME PANEL
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(20, 22, 20, 22);
        panel.setBackground(shape(PANEL, 24));

        TextView icon = text("🤖", 42, Color.WHITE);
        panel.addView(icon);

        TextView title = text(
                "What can I help you with?",
                21,
                Color.WHITE
        );
        title.setTypeface(null, Typeface.BOLD);
        panel.addView(title);

        addPanelSpace(panel, 10);

        TextView desc = text(
                "Ask anything. Learn something new, " +
                "create ideas and explore the power of AI.",
                14,
                Color.LTGRAY
        );
        panel.addView(desc);

        root.addView(panel);

        addSpace(25);

        // QUICK ACTIONS
        TextView quick = text(
                "Explore AI",
                20,
                Color.WHITE
        );
        quick.setTypeface(null, Typeface.BOLD);
        root.addView(quick);

        addSpace(15);

        addAction("✍  Write Something", "Create stories and content");
        addAction("💻  Coding Assistant", "Get help with programming");
        addAction("🌐  Translation", "Translate different languages");
        addAction("📚  Learn Anything", "Explore new knowledge");
        addAction("🖼  Image Analysis", "Understand uploaded pictures");

        addSpace(25);

        // CHAT INPUT
        LinearLayout inputBox = new LinearLayout(this);
        inputBox.setGravity(Gravity.CENTER_VERTICAL);
        inputBox.setPadding(14, 8, 8, 8);
        inputBox.setBackground(shape(PANEL, 30));

        EditText input = new EditText(this);
        input.setHint("Ask AI anything...");
        input.setHintTextColor(Color.GRAY);
        input.setTextColor(Color.WHITE);
        input.setTextSize(15);
        input.setSingleLine(true);
        input.setBackgroundColor(Color.TRANSPARENT);

        inputBox.addView(input, new LinearLayout.LayoutParams(
                0, 52, 1
        ));

        TextView send = text("➤", 24, Color.WHITE);
        send.setGravity(Gravity.CENTER);
        send.setBackground(shape(BLUE, 50));

        LinearLayout.LayoutParams sendParams =
                new LinearLayout.LayoutParams(48, 48);
        inputBox.addView(send, sendParams);

        send.setOnClickListener(v -> {
            String message = input.getText().toString().trim();

            if (!message.isEmpty()) {
                Toast.makeText(
                        this,
                        "AI Backend will be connected in next step.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        root.addView(inputBox);

        addSpace(25);

        TextView footer = text(
                "AI Chat  •  Your Smart AI Assistant",
                12,
                Color.GRAY
        );
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
    }

    private void addAction(String title, String subtitle) {

        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(16, 15, 16, 15);
        item.setBackground(shape(PANEL, 18));

        TextView name = text(title, 16, CYAN);
        name.setTypeface(null, Typeface.BOLD);
        item.addView(name);

        TextView description = text(subtitle, 13, Color.LTGRAY);
        item.addView(description);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = 10;

        root.addView(item, params);
    }

    private void addSpace(int height) {
        View space = new View(this);
        root.addView(space, new LinearLayout.LayoutParams(1, height));
    }

    private void addPanelSpace(LinearLayout panel, int height) {
        View space = new View(this);
        panel.addView(space,
                new LinearLayout.LayoutParams(1, height));
    }
}
