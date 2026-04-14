package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private ArrayList<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // تجهيز قائمة المنتجات
        productList = SearchActivity.buildProductList();
        adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);

        // زر السلة
        findViewById(R.id.buttonGoToCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, CartActivity.class)); }
        });

        // زر التصنيفات
        findViewById(R.id.buttonCategories).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, CategoryActivity.class)); }
        });

        setupBottomNav();
    }

    private void setupBottomNav() {
        // navHome هو الشاشة الحالية
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, SearchActivity.class)); }
        });
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, CartActivity.class)); }
        });
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, OrdersActivity.class)); }
        });
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(MainActivity.this, ProfileActivity.class)); }
        });
    }
}
