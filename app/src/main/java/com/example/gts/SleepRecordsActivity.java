package com.example.gts;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SleepRecordsActivity extends AppCompatActivity {

    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sleep_records);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);

        btnBack.setOnClickListener(v -> finish());

        // Xử lý chuyển đổi Theme
        updateThemeIcon();
        btnThemeToggle.setOnClickListener(v -> {
            if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            recreate();
        });

        // Load dữ liệu thực tế từ bộ nhớ
        SharedPreferences sharedPref = getSharedPreferences("GTS_PREFS", Context.MODE_PRIVATE);
        String lastSleepDuration = sharedPref.getString("LAST_SLEEP_DURATION", "0시간 0분");
        
        // Cập nhật các thành phần UI khác nếu cần
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }
}
