package com.example.secondtask;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsScreen extends AppCompatActivity {

    RadioButton radioEn, radioAr, radioSmall, radioMed, radioLarge;
    Button saveButton;
    SharedPreferences prefs;
    String currentLang, currentSize;
    TextView settingsTitle, langLabel, sizeLabel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        currentLang = prefs.getString("user_lang", "en");
        currentSize = prefs.getString("font_size", "medium");

        radioEn = findViewById(R.id.radio_en);
        radioAr = findViewById(R.id.radio_ar);
        radioSmall = findViewById(R.id.radio_small);
        radioMed = findViewById(R.id.radio_med);
        radioLarge = findViewById(R.id.radio_large);
        saveButton = findViewById(R.id.save_button);

        settingsTitle = findViewById(R.id.settings_title_text);
        langLabel = findViewById(R.id.lang_label);
        sizeLabel = findViewById(R.id.size_label);

        applyLanguage();

        if (currentLang.equals("ar")) {
            radioAr.setChecked(true);
        } else {
            radioEn.setChecked(true);
        }

        if (currentSize.equals("small")) {
            radioSmall.setChecked(true);
        } else if (currentSize.equals("large")) {
            radioLarge.setChecked(true);
        } else {
            radioMed.setChecked(true);
        }

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedLang = "en";
                if (radioAr.isChecked()) {
                    selectedLang = "ar";
                }

                String selectedSize = "medium";
                if (radioSmall.isChecked()) {
                    selectedSize = "small";
                } else if (radioLarge.isChecked()) {
                    selectedSize = "large";
                }

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("user_lang", selectedLang);
                editor.putString("font_size", selectedSize);
                editor.apply();

               
                finish();
            }
        });
    }

    private void applyLanguage() {
        if (currentLang.equals("ar")) {
            settingsTitle.setText("الإعدادات");
            langLabel.setText("اللغة");
            radioEn.setText("الإنجليزية");
            radioAr.setText("العربية");
            sizeLabel.setText("حجم الخط");
            radioSmall.setText("صغير");
            radioMed.setText("متوسط");
            radioLarge.setText("كبير");
            saveButton.setText("حفظ التغييرات");
        } else {

        }
    }
}