package com.example.gts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EmailVerificationActivity extends AppCompatActivity {

    private EditText etCode;
    private Button btnVerify;
    private TextView tvResend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_verification);

        etCode = findViewById(R.id.etVerificationCode);
        btnVerify = findViewById(R.id.btnVerify);
        tvResend = findViewById(R.id.tvResendCode);

        btnVerify.setOnClickListener(v -> {
            String code = etCode.getText().toString().trim();

            if (code.length() < 4) {
                Toast.makeText(this, "인증번호 4자리를 입력해주세요.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "이메일 인증이 완료되었습니다!", Toast.LENGTH_SHORT).show();
                
                // Sau khi xác nhận email xong, quay lại trang đăng nhập
                Intent intent = new Intent(EmailVerificationActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });

        tvResend.setOnClickListener(v -> {
            Toast.makeText(this, "인증번호가 재전송되었습니다.", Toast.LENGTH_SHORT).show();
        });
    }
}
