package org.telegram.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

public class Astap4esGramSettings {

    private static final String PREFS = "astap4esgram_settings";

    public static void show(Context context) {
        SharedPreferences prefs =
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 30, 40, 20);
        layout.setBackgroundColor(Color.rgb(25, 25, 30));

        TextView title = new TextView(context);
        title.setText("Astap4esGram");
        title.setTextSize(24);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        Switch premium = new Switch(context);
        premium.setText("Визуальная Premium");
        premium.setTextColor(Color.WHITE);
        premium.setChecked(prefs.getBoolean("visual_premium", false));

        premium.setOnCheckedChangeListener((button, checked) ->
            prefs.edit().putBoolean("visual_premium", checked).apply()
        );

        layout.addView(premium);

        new AlertDialog.Builder(context)
            .setTitle("Настройки Astap4esGram")
            .setView(layout)
            .setPositiveButton("Готово", null)
            .show();
    }
}
