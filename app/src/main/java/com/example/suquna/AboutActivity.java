package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

// شاشة "عن التطبيق" - معلومات ثابتة
public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        setupBottomNav();
    }

    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(AboutActivity.this, MainActivity.class)); finish(); }
        });
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(AboutActivity.this, SearchActivity.class)); }
        });
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(AboutActivity.this, CartActivity.class)); }
        });
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(AboutActivity.this, OrdersActivity.class)); }
        });
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(AboutActivity.this, ProfileActivity.class)); }
        });
    }
}
