package com.example.suquna;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private ArrayList<Product> cartList;
    private OnItemRemovedListener listener;

    // واجهة للإشارة للـ Activity بأن عنصراً تم حذفه لتحديث المجموع
    public interface OnItemRemovedListener {
        void onItemRemoved();
    }

    public CartAdapter(Context context, ArrayList<Product> cartList, OnItemRemovedListener listener) {
        this.context = context;
        this.cartList = cartList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        Product product = cartList.get(position);

        holder.cartImage.setImageResource(product.getImageResourceId());
        holder.cartName.setText(product.getName());
        holder.cartPrice.setText(product.getPrice());

        // زر الحذف: يحذف المنتج من السلة ويُحدّث القائمة
        holder.buttonRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                CartManager.removeFromCart(pos);
                cartList.remove(pos);
                notifyItemRemoved(pos);
                notifyItemRangeChanged(pos, cartList.size());
                // نُخبر الـ Activity لتحديث المجموع
                if (listener != null) {
                    listener.onItemRemoved();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView cartImage;
        TextView cartName;
        TextView cartPrice;
        ImageButton buttonRemove;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            cartImage = itemView.findViewById(R.id.imageViewCart);
            cartName = itemView.findViewById(R.id.textViewCartName);
            cartPrice = itemView.findViewById(R.id.textViewCartPrice);
            buttonRemove = itemView.findViewById(R.id.buttonRemoveItem);
        }
    }
}
