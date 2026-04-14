package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// شاشة الطلبات السابقة
public class OrdersActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private OrdersAdapter ordersAdapter;
    private TextView textViewNoOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        recyclerViewOrders = findViewById(R.id.recyclerViewOrders);
        textViewNoOrders = findViewById(R.id.textViewNoOrders);

        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<Order> orderList = OrderManager.getOrderList();

        // إذا لم توجد طلبات نعرض رسالة فارغة
        if (orderList.isEmpty()) {
            textViewNoOrders.setVisibility(View.VISIBLE);
            recyclerViewOrders.setVisibility(View.GONE);
        } else {
            textViewNoOrders.setVisibility(View.GONE);
            recyclerViewOrders.setVisibility(View.VISIBLE);
            ordersAdapter = new OrdersAdapter(this, orderList);
            recyclerViewOrders.setAdapter(ordersAdapter);
        }

        setupBottomNav();
    }

    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(OrdersActivity.this, MainActivity.class)); finish(); }
        });
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(OrdersActivity.this, SearchActivity.class)); }
        });
        findViewById(R.id.navCart).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(OrdersActivity.this, CartActivity.class)); }
        });
        // navOrders هو الشاشة الحالية
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(OrdersActivity.this, ProfileActivity.class)); }
        });
    }
}
