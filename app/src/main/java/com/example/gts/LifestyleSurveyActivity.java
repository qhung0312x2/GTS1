package com.example.gts;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.Calendar;
import java.util.Locale;

public class LifestyleSurveyActivity extends AppCompatActivity {

    private Button btnWakeTime, btnBedTime, btnSubmit;
    private ImageButton btnBack, btnThemeToggle;
    private Spinner spExercise, spPhoneUsage;
    private String wakeTime = "", bedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lifestyle_survey);

        btnBack = findViewById(R.id.btnBack);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);
        btnWakeTime = findViewById(R.id.btnWakeTime);
        btnBedTime = findViewById(R.id.btnBedTime);
        btnSubmit = findViewById(R.id.btnSubmitSurvey);
        spExercise = findViewById(R.id.spExercise);
        spPhoneUsage = findViewById(R.id.spPhoneUsage);

        // Nút quay lại
        btnBack.setOnClickListener(v -> finish());

        // Xử lý chuyển đổi Theme
        updateThemeIcon();
        btnThemeToggle.setOnClickListener(v -> {
            int currentMode = AppCompatDelegate.getDefaultNightMode();
            if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            }
            recreate(); // Khởi động lại Activity để áp dụng giao diện mới
        });

        // Setup Spinners với giao diện tùy chỉnh để dễ nhìn hơn
        String[] exerciseLevels = {"전혀 안 함", "주 1~2회", "주 3~4회", "매일"};
        ArrayAdapter<String> exerciseAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, exerciseLevels);
        exerciseAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spExercise.setAdapter(exerciseAdapter);

        String[] phoneLevels = {"사용 안 함", "30분 미만", "1시간 내외", "2시간 이상"};
        ArrayAdapter<String> phoneAdapter = new ArrayAdapter<>(this, R.layout.spinner_item, phoneLevels);
        phoneAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPhoneUsage.setAdapter(phoneAdapter);

        btnWakeTime.setOnClickListener(v -> showTimePicker(true));
        btnBedTime.setOnClickListener(v -> showTimePicker(false));

        btnSubmit.setOnClickListener(v -> {
            if (wakeTime.isEmpty() || bedTime.isEmpty()) {
                Toast.makeText(this, "모든 시간을 선택해주세요!", Toast.LENGTH_SHORT).show();
            } else {
                saveUserData();
                Intent intent = new Intent(LifestyleSurveyActivity.this, RoutineResultActivity.class);
                intent.putExtra("WAKE_TIME", wakeTime);
                intent.putExtra("BED_TIME", bedTime);
                startActivity(intent);
                finish();
            }
        });
    }

    private void updateThemeIcon() {
        int currentMode = AppCompatDelegate.getDefaultNightMode();
        if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void saveUserData() {
        SharedPreferences sharedPref = getSharedPreferences("GTS_PREFS", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString("WAKE_TIME", wakeTime);
        editor.putString("BED_TIME", bedTime);
        editor.putInt("EXERCISE_LEVEL", spExercise.getSelectedItemPosition());
        editor.putInt("PHONE_USAGE", spPhoneUsage.getSelectedItemPosition());
        editor.apply();
    }

    private void showTimePicker(boolean isWakeTime) {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minuteOfHour) -> {
            String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minuteOfHour);
            if (isWakeTime) {
                wakeTime = time;
                btnWakeTime.setText("기상 시간: " + time);
            } else {
                bedTime = time;
                btnBedTime.setText("취침 시간: " + time);
            }
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
        timePickerDialog.show();
    }
}
