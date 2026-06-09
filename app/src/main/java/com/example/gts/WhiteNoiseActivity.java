package com.example.gts;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class WhiteNoiseActivity extends AppCompatActivity {

    private boolean isPlaying = false;
    private TextView tvSoundName;
    private ImageView ivCurrentSound;
    private FloatingActionButton fabPlay;
    private ImageButton btnThemeToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_white_noise);

        // Ánh xạ View
        tvSoundName = findViewById(R.id.tvSoundName);
        ivCurrentSound = findViewById(R.id.ivCurrentSound);
        fabPlay = findViewById(R.id.fabPlay);
        btnThemeToggle = findViewById(R.id.btnThemeToggle);
        
        LinearLayout layoutRain = findViewById(R.id.layoutRain);
        LinearLayout layoutForest = findViewById(R.id.layoutForest);
        LinearLayout layoutWaves = findViewById(R.id.layoutWaves);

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

        // Xử lý chọn âm thanh
        layoutRain.setOnClickListener(v -> selectSound("빗소리 (Rain)", R.drawable.ic_music_note, 0xFFF9D71C));
        layoutForest.setOnClickListener(v -> selectSound("숲소리 (Forest)", R.drawable.ic_music_note, 0xFF10B981));
        layoutWaves.setOnClickListener(v -> selectSound("파도소리 (Waves)", R.drawable.ic_music_note, 0xFF06B6D4));

        // Nút Play/Pause
        fabPlay.setOnClickListener(v -> {
            isPlaying = !isPlaying;
            if (isPlaying) {
                fabPlay.setImageResource(android.R.drawable.ic_media_pause);
                Toast.makeText(this, tvSoundName.getText() + " 재생 시작", Toast.LENGTH_SHORT).show();
            } else {
                fabPlay.setImageResource(android.R.drawable.ic_media_play);
                Toast.makeText(this, "재생 중지", Toast.LENGTH_SHORT).show();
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

    private void selectSound(String name, int iconRes, int color) {
        tvSoundName.setText(name);
        ivCurrentSound.setImageResource(iconRes);
        ivCurrentSound.setColorFilter(color);
        if (isPlaying) {
            Toast.makeText(this, name + " 전환됨", Toast.LENGTH_SHORT).show();
        }
    }
}
