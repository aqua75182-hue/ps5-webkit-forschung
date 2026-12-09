package com.aquahoshino.gta5aiplayer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.*;
import android.view.ViewGroup;

public class MainActivity extends Activity {
    private final String[] missions = {
        "Prolog", "Franklin und Lamar", "Komplikationen", "Chop",
        "Vater und Sohn", "Eheberatung", "Daddy's Little Girl",
        "Freundschaftsanfrage", "Die lange Strecke", "Der Juwelenraub"
    };
    private int done = 0;
    private TextView progress;
    private SharedPreferences prefs;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("mission_progress", MODE_PRIVATE);
        getWindow().setStatusBarColor(Color.rgb(15,15,22));
        getWindow().setNavigationBarColor(Color.rgb(15,15,22));

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24,28,24,28);
        root.setBackgroundColor(Color.rgb(15,15,22));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("GTA 5 AI PLAYER");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView sub = new TextView(this);
        sub.setText("PS5 • Android-Steuerzentrale • Prototyp");
        sub.setTextColor(Color.LTGRAY);
        sub.setPadding(0,6,0,20);
        root.addView(sub);

        TextView status = new TextView(this);
        status.setText("VERBINDUNG\nNicht verbunden – starte PS Remote Play separat.");
        status.setTextColor(Color.rgb(225,215,255));
        status.setPadding(16,16,16,16);
        status.setBackgroundColor(Color.rgb(37,31,55));
        root.addView(status);

        TextView note = new TextView(this);
        note.setText("\nHINWEIS\nDiese Version ist ein Missions-Tracker. Sie liest noch kein PS5-Bild aus und sendet keine Controller-Eingaben. Die offizielle PS Remote Play-App stellt dafür keine öffentliche Schnittstelle bereit.");
        note.setTextColor(Color.rgb(255,220,160));
        root.addView(note);

        TextView head = new TextView(this);
        head.setText("\nSTORY-FORTSCHRITT");
        head.setTextColor(Color.WHITE);
        head.setTextSize(18);
        head.setTypeface(null,Typeface.BOLD);
        root.addView(head);

        progress = new TextView(this);
        progress.setTextColor(Color.rgb(190,170,255));
        progress.setPadding(0,8,0,12);
        root.addView(progress);

        for (int i=0;i<missions.length;i++) {
            final int index=i;
            CheckBox cb = new CheckBox(this);
            cb.setText(missions[i]);
            cb.setTextColor(Color.WHITE);
            cb.setButtonTintList(android.content.res.ColorStateList.valueOf(Color.rgb(170,130,255)));
            cb.setChecked(prefs.getBoolean("m"+i,false));
            if (cb.isChecked()) done++;
            cb.setOnCheckedChangeListener((button, checked) -> {
                prefs.edit().putBoolean("m"+index,checked).apply();
                done += checked ? 1 : -1;
                updateProgress();
            });
            root.addView(cb);
        }
        updateProgress();

        Button remote = new Button(this);
        remote.setText("PS Remote Play öffnen");
        remote.setOnClickListener(v -> {
            Intent i = getPackageManager().getLaunchIntentForPackage("com.playstation.remoteplay");
            if (i != null) startActivity(i);
            else Toast.makeText(this,"PS Remote Play wurde nicht gefunden.",Toast.LENGTH_LONG).show();
        });
        root.addView(remote);

        TextView footer = new TextView(this);
        footer.setText("\nNächster Schritt: unterstützte Möglichkeiten für Bildübertragung und Eingabe prüfen. Gib niemals dein PSN-Passwort in diese App ein.");
        footer.setTextColor(Color.GRAY);
        footer.setPadding(0,12,0,0);
        root.addView(footer);
        setContentView(scroll);
    }

    private void updateProgress() {
        if (progress != null) progress.setText(done + " von " + missions.length + " Demo-Einträgen erledigt");
    }
}
