package com.example.gts;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.Calendar;
import java.util.Locale;

public class SmartAlarmActivity extends AppCompatActivity {

    private TextView tvCurrentAlarmTime;
    private Button btnSetAlarm;
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_alarm);

        ImageButton btnBack = findViewById(R.id.btnBack);
        tvCurrentAlarmTime = findViewById(R.id.tvCurrentAlarmTime);
        btnSetAlarm = findViewById(R.id.btnSetAlarm);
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

        // Cho phép người dùng nhấn vào giờ để thay đổi
        tvCurrentAlarmTime.setOnClickListener(v -> showTimePicker());

        btnSetAlarm.setOnClickListener(v -> {
            String time = tvCurrentAlarmTime.getText().toString();
            Toast.makeText(this, time + " 알람이 설정되었습니다. 지능형 기상 보조 활성화!", Toast.LENGTH_LONG).show();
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

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minuteOfHour) -> {
            String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
            tvCurrentAlarmTime.setText(time);
        }, hour, minute, true);
        timePickerDialog.show();
    }
}
