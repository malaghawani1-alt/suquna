package com.example.suquna;

import java.util.ArrayList;

// كلاس يمثل طلباً واحداً تم إتمامه
public class Order {

    private int orderNumber;           // رقم الطلب
    private ArrayList<Product> products; // قائمة المنتجات في الطلب
    private int totalPrice;            // المجموع الكلي
    private String orderDate;          // تاريخ ووقت الطلب

    public Order(int orderNumber, ArrayList<Product> products, int totalPrice, String orderDate) {
        this.orderNumber = orderNumber;
        this.products = products;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
    }

    public int getOrderNumber() { return orderNumber; }
    public ArrayList<Product> getProducts() { return products; }
    public int getTotalPrice() { return totalPrice; }
    public String getOrderDate() { return orderDate; }
    public int getItemCount() { return products.size(); }
}
