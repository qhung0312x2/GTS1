package com.example.gts;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SleepTrackingActivity extends AppCompatActivity {

    private TextView tvCurrentTime;
    private Handler handler = new Handler();
    private Runnable timeRunnable;
    private long startTime;
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sleep_tracking);

        startTime = System.currentTimeMillis();
        tvCurrentTime = findViewById(R.id.tvCurrentTime);
        Button btnWakeUp = findViewById(R.id.btnWakeUp);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);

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

        timeRunnable = new Runnable() {
            @Override
            public void run() {
                String currentTime = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
                tvCurrentTime.setText(currentTime);
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(timeRunnable);

        btnWakeUp.setOnClickListener(v -> {
            saveSleepSession();
            Toast.makeText(this, "좋은 아침입니다! 수면 데이터가 저장되었습니다.", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, SleepRecordsActivity.class));
            finish();
        });
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void saveSleepSession() {
        long endTime = System.currentTimeMillis();
        long durationMillis = endTime - startTime;
        
        // Chuyển đổi sang định dạng (ví dụ: 7h 30m) - ở đây giả lập dữ liệu tốt
        String duration = "7시간 30분"; 
        String date = new SimpleDateFormat("MM월 dd일", Locale.getDefault()).format(new Date());

        SharedPreferences sharedPref = getSharedPreferences("GTS_PREFS", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString("LAST_SLEEP_DURATION", duration);
        editor.putString("LAST_SLEEP_DATE", date);
        editor.apply();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(timeRunnable);
    }
}
