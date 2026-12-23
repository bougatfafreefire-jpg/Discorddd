package com.example.discordfakeactivitymobile;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

public class MainActivity extends Activity {
    int bg = Color.rgb(16, 20, 29), panel = Color.rgb(28, 35, 48), accent = Color.rgb(88, 101, 242);
    EditText game, details, state;
    TextView preview;
    TextView text(String s, int size, int color) {
        TextView v = new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(color);
        return v;
    }
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView scroll = new ScrollView(this); scroll.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this); root.setOrientation(1); root.setPadding(24,36,24,24);
        scroll.addView(root); setContentView(scroll);
        TextView title = text("DISCORD ACTIVITY", 24, Color.WHITE); title.setTypeface(null, Typeface.BOLD);
        root.addView(title);
        TextView sub = text("MOBILE LAUNCHER • PREVIEW MODE", 12, 0xffaab4c5); root.addView(sub);
        addSpace(root,24);
        LinearLayout card = new LinearLayout(this); card.setOrientation(1); card.setPadding(18,18,18,18); card.setBackgroundColor(panel);
        root.addView(card, new LinearLayout.LayoutParams(-1,-2));
        TextView heading = text("Create an activity",18,Color.WHITE); heading.setTypeface(null,Typeface.BOLD); card.addView(heading);
        game = field("Game name"); details = field("What are you doing?"); state = field("Extra details (optional)");
        card.addView(game); card.addView(details); card.addView(state);
        Button update = new Button(this); update.setText("UPDATE PREVIEW"); update.setTextColor(Color.WHITE); update.setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent)); card.addView(update);
        addSpace(root,20);
        TextView ph = text("DISCORD RICH PRESENCE PREVIEW",13,0xffaab4c5); root.addView(ph);
        LinearLayout p = new LinearLayout(this); p.setOrientation(1); p.setPadding(18,18,18,18); p.setBackgroundColor(panel);
        root.addView(p, new LinearLayout.LayoutParams(-1,-2));
        preview = text("Playing a game\nChoose a game and update the preview.",16,Color.WHITE); p.addView(preview);
        update.setOnClickListener(v -> {
            String name = game.getText().toString().trim();
            if(name.isEmpty()) name = "Your game";
            String d = details.getText().toString().trim();
            String s = state.getText().toString().trim();
            preview.setText("Playing " + name + (d.isEmpty() ? "" : "\n" + d) + (s.isEmpty() ? "" : "\n" + s));
        });
        addSpace(root,18);
        TextView note = text("Important: this app only creates a local preview. Discord does not provide Android apps with an official way to set a personal account's Game Activity using the Windows RPC method used by the original project.",13,0xffffcc80);
        root.addView(note);
    }
    EditText field(String hint) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setHint(hint); e.setHintTextColor(0xff9aa6b7);
        e.setTextColor(Color.WHITE); e.setPadding(12,8,12,8);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2); lp.topMargin=12; e.setLayoutParams(lp); return e;
    }
    void addSpace(LinearLayout l, int h) { android.view.View v = new android.view.View(this); l.addView(v,new LinearLayout.LayoutParams(1,h)); }
}
