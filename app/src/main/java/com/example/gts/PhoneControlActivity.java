package com.example.gts;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.Locale;

public class PhoneControlActivity extends AppCompatActivity {

    private TextView tvTimer;
    private Button btnStartFocus;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning = false;
    private long timeLeftInMillis = 2700000; // 45분 기본값
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone_control);

        ImageButton btnBack = findViewById(R.id.btnBack);
        tvTimer = findViewById(R.id.tvTimer);
        btnStartFocus = findViewById(R.id.btnStartFocus);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);

        btnBack.setOnClickListener(v -> finish());
        
        // 테마 전환 처리
        updateThemeIcon();
        btnThemeToggle.setOnClickListener(v -> {
            if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            recreate();
        });

        btnStartFocus.setOnClickListener(v -> {
            if (isTimerRunning) {
                stopTimer();
            } else {
                startTimer();
            }
        });
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateCountDownText();
            }

            @Override
            public void onFinish() {
                isTimerRunning = false;
                btnStartFocus.setText("집중 완료!");
                Toast.makeText(PhoneControlActivity.this, "수면 준비 완료! 이제 화면을 꺼주세요.", Toast.LENGTH_LONG).show();
            }
        }.start();

        isTimerRunning = true;
        btnStartFocus.setText("집중 모드 중단");
        btnStartFocus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFFEF4444));
    }

    private void stopTimer() {
        if (countDownTimer != null) countDownTimer.cancel();
        isTimerRunning = false;
        btnStartFocus.setText("집중 모드 다시 시작");
        btnStartFocus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF8B5CF6));
    }

    private void updateCountDownText() {
        int hours = (int) (timeLeftInMillis / 1000) / 3600;
        int minutes = (int) ((timeLeftInMillis / 1000) % 3600) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;

        String timeLeftFormatted = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds);
        tvTimer.setText(timeLeftFormatted);
    }
}
