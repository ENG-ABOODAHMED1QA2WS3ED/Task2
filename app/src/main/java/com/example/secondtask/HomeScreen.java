package com.example.secondtask;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeScreen extends AppCompatActivity {

    SharedPreferences prefs;
    String currentLang;
    String currentSize;
    TextView title, introTitle, contentText;
    Button learnMoreButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        currentLang = prefs.getString("user_lang", "en");
        currentSize = prefs.getString("font_size", "medium");

        title = findViewById(R.id.title_text);
        introTitle = findViewById(R.id.intro_title_text);
        contentText = findViewById(R.id.content_text);
        learnMoreButton = findViewById(R.id.learn_more_button);

        ImageButton settingsButton = findViewById(R.id.settings_btn);
        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HomeScreen.this, SettingsScreen.class);
                startActivity(i);
            }
        });

        applySettings();
    }

    @Override
    protected void onResume() {
        super.onResume();

        String newLang = prefs.getString("user_lang", "en");
        String newSize = prefs.getString("font_size", "medium");
        if (!newLang.equals(currentLang) || !newSize.equals(currentSize)) {
            recreate();
        }
    }

    private void applySettings() {
        if (currentLang.equals("ar")) {
            title.setText("تطبيق تعليمي");
            introTitle.setText("ما هو الأندرويد؟");
            contentText.setText("أندرويد هو نظام تشغيل للهواتف المحمولة يعتمد على نسخة معدلة من نواة لينكس وبرامج أخرى مفتوحة المصدر، وهو مصمم بشكل أساسي للأجهزة المحمولة التي تعمل باللمس مثل الهواتف الذكية والأجهزة اللوحية. تم تطوير أندرويد من قبل مجموعة من المطورين المعروفين باسم تحالف الهواتف المفتوحة وبرعاية تجارية من جوجل.");
            learnMoreButton.setText("اعرف المزيد");
        }

        if (currentSize.equals("small")) {
            contentText.setTextSize(14f);
        } else if (currentSize.equals("medium")) {
            contentText.setTextSize(18f);
        } else if (currentSize.equals("large")) {
            contentText.setTextSize(22f);
        }
    }
}