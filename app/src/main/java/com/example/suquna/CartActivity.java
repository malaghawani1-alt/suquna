package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnItemRemovedListener {

    private RecyclerView recyclerViewCart;
    private CartAdapter cartAdapter;
    private TextView textViewTotal;
    private TextView textViewEmpty;
    private Button buttonOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        textViewTotal    = findViewById(R.id.textViewTotal);
        textViewEmpty    = findViewById(R.id.textViewEmpty);
        buttonOrder      = findViewById(R.id.buttonOrder);

        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<Product> cartItems = CartManager.getCartList();
        cartAdapter = new CartAdapter(this, cartItems, this);
        recyclerViewCart.setAdapter(cartAdapter);

        updateCartView();

        buttonOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (CartManager.getCartCount() == 0) {
                    Toast.makeText(CartActivity.this, "السلة فارغة! أضف منتجات أولاً.", Toast.LENGTH_SHORT).show();
                } else {
                    // حفظ الطلب في OrderManager قبل تفريغ السلة
                    OrderManager.placeOrder(CartManager.getCartList(), CartManager.getTotalPrice());
                    CartManager.clearCart();
                    cartAdapter.notifyDataSetChanged();
                    updateCartView();
                    Toast.makeText(CartActivity.this,
                            "✅ تم إرسال طلبك بنجاح!\nيمكنك متابعته في 'طلباتي' 📦",
                            Toast.LENGTH_LONG).show();
                }
            }
        });

        setupBottomNav();
    }

    private void updateCartView() {
        int total = CartManager.getTotalPrice();
        textViewTotal.setText("المجموع الكلي: " + total + " شيكل");

        if (CartManager.getCartCount() == 0) {
            textViewEmpty.setVisibility(View.VISIBLE);
            recyclerViewCart.setVisibility(View.GONE);
        } else {
            textViewEmpty.setVisibility(View.GONE);
            recyclerViewCart.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onItemRemoved() { updateCartView(); }

    private void setupBottomNav() {
        findViewById(R.id.navHome).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CartActivity.this, MainActivity.class)); finish(); }
        });
        findViewById(R.id.navSearch).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CartActivity.this, SearchActivity.class)); }
        });
        // navCart هو الشاشة الحالية
        findViewById(R.id.navOrders).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CartActivity.this, OrdersActivity.class)); }
        });
        findViewById(R.id.navProfile).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(CartActivity.this, ProfileActivity.class)); }
        });
    }
}
