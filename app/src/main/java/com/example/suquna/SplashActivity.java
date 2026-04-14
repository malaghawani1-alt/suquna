package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

// شاشة البداية - تظهر لمدة 2.5 ثانية ثم تنتقل لشاشة تسجيل الدخول تلقائياً
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // ننتظر 2500 ميللي ثانية (2.5 ثانية) ثم ننتقل
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // نغلق شاشة السبلاش حتى لا يرجع لها بزر الرجوع
            }
        }, 2500);
    }
}
