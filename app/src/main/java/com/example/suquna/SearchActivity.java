package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// شاشة البحث - تصفي المنتجات في الوقت الفعلي أثناء الكتابة
public class SearchActivity extends AppCompatActivity {

    private EditText editTextSearch;
    private RecyclerView recyclerViewSearch;
    private ProductAdapter searchAdapter;
    private ArrayList<Product> allProducts;
    private ArrayList<Product> filteredProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        editTextSearch = findViewById(R.id.editTextSearch);
        recyclerViewSearch = findViewById(R.id.recyclerViewSearch);
        recyclerViewSearch.setLayoutManager(new LinearLayoutManager(this));

        // نفس قائمة المنتجات المعرّفة في المشروع
        allProducts = buildProductList();
        filteredProducts = new ArrayList<>(allProducts);

        searchAdapter = new ProductAdapter(this, filteredProducts);
        recyclerViewSearch.setAdapter(searchAdapter);

        // نستمع لكل تغيير في خانة البحث ونصفي النتائج فوراً
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterProducts(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });

        setupBottomNav();
    }

    // دالة التصفية - تبحث في اسم المنتج
    private void filterProducts(String query) {
        filteredProducts.clear();
        if (query.isEmpty()) {
            filteredProducts.addAll(allProducts);
        } else {
            for (Product product : allProducts) {
                if (product.getName().contains(query)) {
                    filteredProducts.add(product);
                }
            }
        }
        searchAdapter.notifyDataSetChanged();
    }

    // بناء قائمة المنتجات (مشتركة بين الشاشات)
    public static ArrayList<Product> buildProductList() {
        ArrayList<Product> list = new ArrayList<>();
        list.add(new Product("سمن بري", "50 شيكل", "سمن بري طبيعي 100% من أجود المراعي، ممتاز للطبخ وإضافة نكهة رائعة وأصيلة للحلويات الشعبية.", R.drawable.product_samen));
        list.add(new Product("بخور عود", "120 شيكل", "بخور عود أصلي برائحة فاخرة تدوم طويلاً، مناسب للمناسبات الخاصة والجلسات اليومية المميزة.", R.drawable.product_bakhoor));
        list.add(new Product("عسل سدر", "250 شيكل", "عسل سدر جبلي طبيعي ومضمون، قطفة أولى لا تُعالَج. مفيد جداً للصحة والمناعة.", R.drawable.product_honey));
        list.add(new Product("تمر خلاص", "80 شيكل", "تمر خلاص الأحساء الفاخر ذو الحبة الكبيرة، مكنوز بعناية بدون إضافات أو مواد حافظة.", R.drawable.product_dates));
        list.add(new Product("قهوة عربية", "40 شيكل", "قهوة عربية شقراء محمصة على الطريقة الأصيلة بالهيل والزعفران، تُقدَّم في الدلّة التراثية.", R.drawable.product_coffee));
        return list;
    }

    // إعداد أزرار شريط التنقل السفلي
    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(SearchActivity.this, MainActivity.class)); finish(); }
        });
        // navSearch هو الشاشة الحالية - لا نفعل شيئاً
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(SearchActivity.this, CartActivity.class)); }
        });
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(SearchActivity.this, OrdersActivity.class)); }
        });
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(SearchActivity.this, ProfileActivity.class)); }
        });
    }
}
