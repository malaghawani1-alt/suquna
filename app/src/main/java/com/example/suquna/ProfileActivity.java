package com.example.suquna;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// شاشة الملف الشخصي - تحفظ بيانات المستخدم باستخدام SharedPreferences
public class ProfileActivity extends AppCompatActivity {

    private EditText editName, editPhone, editAddress, editEmail;
    private Button buttonSave;

    // اسم مجموعة البيانات المحفوظة
    private static final String PREFS_NAME = "UserProfile";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        editName    = findViewById(R.id.editProfileName);
        editPhone   = findViewById(R.id.editProfilePhone);
        editAddress = findViewById(R.id.editProfileAddress);
        editEmail   = findViewById(R.id.editProfileEmail);
        buttonSave  = findViewById(R.id.buttonSaveProfile);

        // تحميل البيانات المحفوظة مسبقاً (إن وجدت)
        loadProfileData();

        // زر الحفظ
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileData();
                Toast.makeText(ProfileActivity.this, "✅ تم حفظ البيانات بنجاح!", Toast.LENGTH_SHORT).show();
            }
        });

        setupBottomNav();
    }

    // حفظ البيانات في SharedPreferences
    private void saveProfileData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("name",    editName.getText().toString().trim());
        editor.putString("phone",   editPhone.getText().toString().trim());
        editor.putString("address", editAddress.getText().toString().trim());
        editor.putString("email",   editEmail.getText().toString().trim());
        editor.apply();
    }

    // تحميل البيانات المحفوظة في الحقول
    private void loadProfileData() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        editName.setText(prefs.getString("name", ""));
        editPhone.setText(prefs.getString("phone", ""));
        editAddress.setText(prefs.getString("address", ""));
        editEmail.setText(prefs.getString("email", ""));
    }

    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(ProfileActivity.this, MainActivity.class)); finish(); }
        });
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(ProfileActivity.this, SearchActivity.class)); }
        });
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(ProfileActivity.this, CartActivity.class)); }
        });
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(ProfileActivity.this, OrdersActivity.class)); }
        });
        // navProfile هو الشاشة الحالية
    }

    // الانتقال لشاشة "عن التطبيق"
    public void goToAbout(View view) {
        startActivity(new Intent(ProfileActivity.this, AboutActivity.class));
    }
}
