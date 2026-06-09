package com.example.gts;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Sử dụng Handler để trì hoãn việc chuyển màn hình
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Chuyển từ SplashActivity sang LoginActivity
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Đóng SplashActivity để người dùng không quay lại được bằng nút Back
            }
        }, 2500); // 2500ms = 2.5 giây
    }
}
