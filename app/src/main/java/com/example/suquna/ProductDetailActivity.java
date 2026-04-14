package com.example.suquna;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    private ImageView imageViewDetail;
    private TextView textViewNameDetail;
    private TextView textViewPriceDetail;
    private TextView textViewDescDetail;
    private Button buttonAddToCart;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // ربط العناصر من الـ XML
        imageViewDetail = findViewById(R.id.imageViewDetail);
        textViewNameDetail = findViewById(R.id.textViewNameDetail);
        textViewPriceDetail = findViewById(R.id.textViewPriceDetail);
        textViewDescDetail = findViewById(R.id.textViewDescDetail);
        buttonAddToCart = findViewById(R.id.buttonAddToCart);
        buttonBack = findViewById(R.id.buttonBack);

        // استلام بيانات المنتج من الشاشة الرئيسية
        Product product = (Product) getIntent().getSerializableExtra("product_data");

        // عرض بيانات المنتج
        if (product != null) {
            imageViewDetail.setImageResource(product.getImageResourceId());
            textViewNameDetail.setText(product.getName());
            textViewPriceDetail.setText(product.getPrice());
            textViewDescDetail.setText(product.getDescription());
        }

        // زر إضافة للسلة - يُضيف المنتج للسلة ويعرض رسالة
        buttonAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (product != null) {
                    CartManager.addToCart(product);
                    Toast.makeText(
                            ProductDetailActivity.this,
                            "✅ تمت إضافة " + product.getName() + " للسلة!\nالسلة تحتوي الآن على " + CartManager.getCartCount() + " منتج",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // زر الرجوع - يعود للشاشة السابقة
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // يغلق الشاشة الحالية ويرجع للسابقة تلقائياً
            }
        });
    }
}
