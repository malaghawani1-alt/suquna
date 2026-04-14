package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// شاشة التصنيفات - تعرض المنتجات مصنّفة حسب نوعها
public class CategoryActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCategory;
    private ProductAdapter categoryAdapter;
    private ArrayList<Product> filteredList;
    private ArrayList<Product> allProducts;

    // أزرار التصنيفات
    private Button btnFood, btnIncense, btnHoney, btnDrinks, btnAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        btnAll     = findViewById(R.id.btnCategoryAll);
        btnFood    = findViewById(R.id.btnCategoryFood);
        btnIncense = findViewById(R.id.btnCategoryIncense);
        btnHoney   = findViewById(R.id.btnCategoryHoney);
        btnDrinks  = findViewById(R.id.btnCategoryDrinks);

        recyclerViewCategory = findViewById(R.id.recyclerViewCategory);
        recyclerViewCategory.setLayoutManager(new LinearLayoutManager(this));

        allProducts = SearchActivity.buildProductList();
        filteredList = new ArrayList<>(allProducts);

        categoryAdapter = new ProductAdapter(this, filteredList);
        recyclerViewCategory.setAdapter(categoryAdapter);

        // زر "الكل" - يعرض جميع المنتجات
        btnAll.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { showCategory("الكل"); }
        });

        // زر "مواد غذائية" - السمن والتمر
        btnFood.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { showCategory("غذاء"); }
        });

        // زر "بخور وعطور"
        btnIncense.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { showCategory("بخور"); }
        });

        // زر "عسل"
        btnHoney.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { showCategory("عسل"); }
        });

        // زر "مشروبات" - القهوة
        btnDrinks.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { showCategory("مشروبات"); }
        });

        setupBottomNav();
    }

    // عرض المنتجات حسب التصنيف المختار
    private void showCategory(String category) {
        filteredList.clear();

        for (Product product : allProducts) {
            switch (category) {
                case "الكل":
                    filteredList.add(product);
                    break;
                case "غذاء":
                    if (product.getName().contains("سمن") || product.getName().contains("تمر")) {
                        filteredList.add(product);
                    }
                    break;
                case "بخور":
                    if (product.getName().contains("بخور")) {
                        filteredList.add(product);
                    }
                    break;
                case "عسل":
                    if (product.getName().contains("عسل")) {
                        filteredList.add(product);
                    }
                    break;
                case "مشروبات":
                    if (product.getName().contains("قهوة")) {
                        filteredList.add(product);
                    }
                    break;
            }
        }
        categoryAdapter.notifyDataSetChanged();
    }

    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CategoryActivity.this, MainActivity.class)); finish(); }
        });
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CategoryActivity.this, SearchActivity.class)); }
        });
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CategoryActivity.this, CartActivity.class)); }
        });
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CategoryActivity.this, OrdersActivity.class)); }
        });
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CategoryActivity.this, ProfileActivity.class)); }
        });
    }
}
