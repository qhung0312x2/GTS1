package com.example.gts;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.card.MaterialCardView;

public class SmartLightingActivity extends AppCompatActivity {

    private SeekBar sbBrightness, sbColorTemp;
    private ImageView ivLightStatus;
    private MaterialCardView presetReading, presetRelax, presetSleep;
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_lighting);

        // Ánh xạ View
        ImageButton btnBack = findViewById(R.id.btnBack);
        ivLightStatus = findViewById(R.id.ivLightStatus);
        sbBrightness = findViewById(R.id.sbBrightness);
        sbColorTemp = findViewById(R.id.sbColorTemp);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);
        
        presetReading = findViewById(R.id.presetReading);
        presetRelax = findViewById(R.id.presetRelax);
        presetSleep = findViewById(R.id.presetSleep);
        
        Button btnAutoDimming = findViewById(R.id.btnAutoDimming);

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

        // Thiết lập sự kiện cho các Presets
        presetReading.setOnClickListener(v -> applyPreset(80, 20, "독서 모드 활성화"));
        presetRelax.setOnClickListener(v -> applyPreset(40, 70, "휴식 모드 활성화"));
        presetSleep.setOnClickListener(v -> applyPreset(10, 100, "수면 모드 활성화 (최저 조도)"));

        // Lắng nghe thay đổi thanh trượt
        sbBrightness.setOnSeekBarChangeListener(new SimpleSeekBarListener() {
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                updateVisualAlpha(seekBar.getProgress());
            }
        });

        btnAutoDimming.setOnClickListener(v -> {
            Toast.makeText(this, "주변 환경에 따라 조도를 자동으로 조절합니다.", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateThemeIcon() {
        if (AppCompatDelegate.getDefaultNightMode() == AppCompatDelegate.MODE_NIGHT_YES) {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_full);
        } else {
            btnThemeToggle.setImageResource(R.drawable.ic_moon_crescent);
        }
    }

    private void applyPreset(int brightness, int temp, String message) {
        sbBrightness.setProgress(brightness);
        sbColorTemp.setProgress(temp);
        updateVisualAlpha(brightness);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    private void updateVisualAlpha(int progress) {
        float alpha = 0.3f + (progress / 100f) * 0.7f;
        ivLightStatus.setAlpha(alpha);
    }

    private abstract static class SimpleSeekBarListener implements SeekBar.OnSeekBarChangeListener {
        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {}
        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {}
    }
}
