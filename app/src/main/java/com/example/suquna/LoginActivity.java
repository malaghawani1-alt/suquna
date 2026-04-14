package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// شاشة تسجيل الدخول البسيطة - البيانات ثابتة داخل الكود للتجربة
public class LoginActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextPassword;
    private Button buttonLogin;

    // بيانات الدخول الثابتة (للتجربة فقط - في التطبيق الحقيقي تكون من قاعدة بيانات)
    private final String CORRECT_USERNAME = "suquna";
    private final String CORRECT_PASSWORD = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editTextUsername.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // التحقق من أن الحقول غير فارغة
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "يرجى إدخال جميع الحقول", Toast.LENGTH_SHORT).show();
                    return;
                }

                // التحقق من صحة البيانات
                if (username.equals(CORRECT_USERNAME) && password.equals(CORRECT_PASSWORD)) {
                    Toast.makeText(LoginActivity.this, "أهلاً وسهلاً بك في سوقنا! 🎉", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LoginActivity.this, MainActivity.class));
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this,
                            "بيانات الدخول غير صحيحة!\nالمستخدم: suquna | كلمة المرور: 1234",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
