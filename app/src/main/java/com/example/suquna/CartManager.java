package com.example.suquna;

import java.util.ArrayList;

// كلاس ثابت لإدارة سلة التسوق في كل مكان بالتطبيق
public class CartManager {

    // قائمة ثابتة تخزن جميع المنتجات التي أضافها المستخدم للسلة
    private static ArrayList<Product> cartList = new ArrayList<>();

    // إضافة منتج للسلة
    public static void addToCart(Product product) {
        cartList.add(product);
    }

    // الحصول على قائمة السلة
    public static ArrayList<Product> getCartList() {
        return cartList;
    }

    // الحصول على عدد المنتجات في السلة
    public static int getCartCount() {
        return cartList.size();
    }

    // حذف منتج من السلة بناءً على موقعه في القائمة
    public static void removeFromCart(int position) {
        if (position >= 0 && position < cartList.size()) {
            cartList.remove(position);
        }
    }

    // حساب المجموع الكلي - نستخرج الرقم من النص مثل "50 شيكل" فنأخذ الرقم 50
    public static int getTotalPrice() {
        int total = 0;
        for (Product product : cartList) {
            try {
                String priceText = product.getPrice().replace("شيكل", "").trim();
                total += Integer.parseInt(priceText);
            } catch (NumberFormatException e) {
                // نتجاهل الخطأ إذا لم يكن الرقم واضحاً
            }
        }
        return total;
    }

    // تفريغ السلة بالكامل بعد إتمام الطلب
    public static void clearCart() {
        cartList.clear();
    }
}
