package com.example.suquna;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

// كلاس ثابت لإدارة قائمة الطلبات المكتملة
public class OrderManager {

    // قائمة ثابتة تخزن جميع الطلبات التي تمت
    private static ArrayList<Order> orderList = new ArrayList<>();

    // عداد لرقم الطلب التلقائي
    private static int orderCounter = 1001;

    // حفظ طلب جديد عند إتمام الشراء
    public static void placeOrder(ArrayList<Product> products, int total) {
        // نأخذ نسخة من تاريخ ووقت الطلب الآن
        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());

        // ننشئ طلباً جديداً بنسخة من المنتجات (حتى لا تتأثر عند تفريغ السلة)
        Order newOrder = new Order(orderCounter++, new ArrayList<>(products), total, date);
        orderList.add(newOrder);
    }

    // الحصول على قائمة الطلبات
    public static ArrayList<Order> getOrderList() {
        return orderList;
    }

    // عدد الطلبات
    public static int getOrderCount() {
        return orderList.size();
    }
}
