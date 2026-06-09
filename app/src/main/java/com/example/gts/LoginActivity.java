package com.example.gts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvRegister, tvResendVerify, tvForgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Ánh xạ View
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvResendVerify = findViewById(R.id.tvResendVerify);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        // Xử lý đăng nhập
        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "사용자 이름과 비밀번호를 모두 입력해주세요.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "GTS 시스템에 연결 중입니다...", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(LoginActivity.this, LifestyleSurveyActivity.class);
                startActivity(intent);
            }
        });

        tvRegister.setOnClickListener(v -> startActivity(new Intent(this, SignupActivity.class)));
        tvResendVerify.setOnClickListener(v -> startActivity(new Intent(this, EmailVerificationActivity.class)));
        tvForgotPassword.setOnClickListener(v -> Toast.makeText(this, "비밀번호 재설정 링크가 이메일로 발송되었습니다.", Toast.LENGTH_LONG).show());
    }
}
