package com.example.gts;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private TextView tvMainBedtime, tvMainWakeup, tvMainSleepHistory;
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các thành phần
        tvMainBedtime = findViewById(R.id.tvMainBedtime);
        tvMainWakeup = findViewById(R.id.tvMainWakeup);
        tvMainSleepHistory = findViewById(R.id.tvMainSleepHistory);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);
        
        MaterialCardView cardPhone = findViewById(R.id.cardPhoneControl);
        MaterialCardView cardLights = findViewById(R.id.cardSmartLights);
        MaterialCardView cardAlarm = findViewById(R.id.cardSmartAlarm);
        MaterialCardView cardNoise = findViewById(R.id.cardWhiteNoise);
        MaterialCardView cardPattern = findViewById(R.id.cardLifePattern);
        MaterialCardView cardRoutine = findViewById(R.id.cardAutoRoutine);
        MaterialCardView cardSleepRecords = findViewById(R.id.cardSleepRecords);

        Button btnStartSleep = findViewById(R.id.btnStartSleep);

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

        // Load dữ liệu
        loadUserData();

        // Sự kiện Click
        cardPhone.setOnClickListener(v -> startActivity(new Intent(this, PhoneControlActivity.class)));
        cardLights.setOnClickListener(v -> startActivity(new Intent(this, SmartLightingActivity.class)));
        cardAlarm.setOnClickListener(v -> startActivity(new Intent(this, SmartAlarmActivity.class)));
        cardNoise.setOnClickListener(v -> startActivity(new Intent(this, WhiteNoiseActivity.class)));
        cardPattern.setOnClickListener(v -> startActivity(new Intent(this, LifestyleSurveyActivity.class)));
        cardRoutine.setOnClickListener(v -> startActivity(new Intent(this, RoutineResultActivity.class)));
        cardSleepRecords.setOnClickListener(v -> startActivity(new Intent(this, SleepRecordsActivity.class)));

        btnStartSleep.setOnClickListener(v -> {
            startActivity(new Intent(this, SleepTrackingActivity.class));
        });
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void loadUserData() {
        SharedPreferences sharedPref = getSharedPreferences("GTS_PREFS", Context.MODE_PRIVATE);
        String bedTime = sharedPref.getString("BED_TIME", "23:00");
        String wakeTime = sharedPref.getString("WAKE_TIME", "07:00");
        tvMainBedtime.setText(bedTime);
        tvMainWakeup.setText(wakeTime);

        String lastSleepDuration = sharedPref.getString("LAST_SLEEP_DURATION", "기록 없음");
        String lastSleepDate = sharedPref.getString("LAST_SLEEP_DATE", "");
        
        if (!lastSleepDate.isEmpty()) {
            tvMainSleepHistory.setText(lastSleepDate + ": " + lastSleepDuration + " - 아주 좋음");
        } else {
            tvMainSleepHistory.setText("어젯밤 수면 기록이 없습니다.");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
    }
}
