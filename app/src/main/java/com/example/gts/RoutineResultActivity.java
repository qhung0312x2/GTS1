package com.example.gts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class RoutineResultActivity extends AppCompatActivity {

    private TextView tvBedtime, tvWakeup, tvStepPhoneTime, tvStepLightTime;
    private Button btnApply, btnEdit;
    private ImageButton btnThemeToggle;
    private SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_routine_result);

        // Ánh xạ View
        tvBedtime = findViewById(R.id.tvRecommendedBedtime);
        tvWakeup = findViewById(R.id.tvRecommendedWakeup);
        tvStepPhoneTime = findViewById(R.id.tvStepPhoneTime);
        tvStepLightTime = findViewById(R.id.tvStepLightTime);
        btnApply = findViewById(R.id.btnApplyRoutine);
        btnEdit = findViewById(R.id.btnEditSurvey);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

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

        // Nhận dữ liệu từ Survey
        String wakeTimeStr = getIntent().getStringExtra("WAKE_TIME");
        String bedTimeStr = getIntent().getStringExtra("BED_TIME");

        if (wakeTimeStr != null) tvWakeup.setText(wakeTimeStr);
        if (bedTimeStr != null) {
            tvBedtime.setText(bedTimeStr);
            updateRoutineSteps(bedTimeStr);
        }

        btnApply.setOnClickListener(v -> {
            Toast.makeText(this, "맞춤형 루틴이 활성화되었습니다!", Toast.LENGTH_SHORT).show();
            // Sau khi áp dụng, đưa người dùng về Dashboard chính
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        btnEdit.setOnClickListener(v -> finish());
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void updateRoutineSteps(String bedtimeStr) {
        try {
            Date bedtime = timeFormat.parse(bedtimeStr);
            Calendar cal = Calendar.getInstance();

            // 1. Hạn chế điện thoại (1 tiếng trước ngủ)
            cal.setTime(bedtime);
            cal.add(Calendar.HOUR, -1);
            String phoneTime = timeFormat.format(cal.getTime());
            tvStepPhoneTime.setText(phoneTime + " - 스마트폰 사용 제한");

            // 2. Điều chỉnh ánh sáng (30 phút trước ngủ)
            cal.setTime(bedtime);
            cal.add(Calendar.MINUTE, -30);
            String lightTime = timeFormat.format(cal.getTime());
            tvStepLightTime.setText(lightTime + " - 조명 낮추기");

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
