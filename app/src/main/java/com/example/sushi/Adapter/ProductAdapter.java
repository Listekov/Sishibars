package com.example.sushi.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.sushi.Navigation.ProductNavigator;
import com.example.sushi.ViewModels.CartViewModel;
import com.example.sushi.Model.Product;
import com.example.sushi.R;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> products;
    private CartViewModel cartViewModel;

    public ProductAdapter(Context context, List<Product> products, CartViewModel cartViewModel) {
        this.context = context;
        this.products = products;
        this.cartViewModel = cartViewModel;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemProduct = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(itemProduct);
    }

    @SuppressLint({"ResourceAsColor", "SetTextI18n"})
    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = products.get(position);
        holder.bind(product);

        holder.textTitle.setText(product.title);
        holder.textDesc.setText(product.description);
        holder.textPrice.setText(product.price + " " + "Р");

        holder.updateCartButton(product);

        String imageUrl = product.image;


        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.product_placeholder)
                .into(holder.imageProduct);
    }

    @Override
    public int getItemCount() {
        return products.size();
    }


    public class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageButton btnCart;
        ImageView imageProduct;
        TextView textTitle, textDesc, textPrice, inStock;


        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            btnCart = itemView.findViewById(R.id.btnCart);
            imageProduct = itemView.findViewById(R.id.imageProduct);
            textTitle = itemView.findViewById(R.id.textTitle);
            textDesc = itemView.findViewById(R.id.textDesc);
            textPrice = itemView.findViewById(R.id.textPrice);
        }

        public void bind(Product product) {

                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        ProductNavigator.open(context, product, imageProduct);
                    }
                });

            btnCart.setOnClickListener(v -> {

                    cartViewModel.toggleCart(product);
                    updateCartButton(product);
            });
        }



        private void updateCartButton(Product product){
            if (cartViewModel.inCart(product)){
                btnCart.setImageResource(R.drawable.ic_minus);
            }else {
                btnCart.setImageResource(R.drawable.ic_plus);
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    public void setProducts(List<Product> products) {
        this.products = new ArrayList<>(products);
        notifyDataSetChanged();
    }
}