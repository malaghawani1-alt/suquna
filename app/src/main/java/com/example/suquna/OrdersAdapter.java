package com.example.suquna;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// المحوّل الخاص بعرض قائمة الطلبات السابقة
public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.OrderViewHolder> {

    private Context context;
    private ArrayList<Order> orderList;

    public OrdersAdapter(Context context, ArrayList<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);
        holder.orderNumber.setText("طلب رقم #" + order.getOrderNumber());
        holder.orderDate.setText("📅 " + order.getOrderDate());
        holder.orderItems.setText("🛍 عدد المنتجات: " + order.getItemCount());
        holder.orderTotal.setText("💰 المجموع: " + order.getTotalPrice() + " شيكل");
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView orderNumber, orderDate, orderItems, orderTotal;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            orderNumber = itemView.findViewById(R.id.textViewOrderNumber);
            orderDate   = itemView.findViewById(R.id.textViewOrderDate);
            orderItems  = itemView.findViewById(R.id.textViewOrderItems);
            orderTotal  = itemView.findViewById(R.id.textViewOrderTotal);
        }
    }
}
