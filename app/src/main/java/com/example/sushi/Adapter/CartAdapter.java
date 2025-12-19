package com.example.sushi.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.sushi.Model.Product;
import com.example.sushi.Navigation.ProductNavigator;
import com.example.sushi.R;
import com.example.sushi.ViewModels.CartViewModel;

import java.util.ArrayList;
import java.util.List;

public class CartAdapter extends  RecyclerView.Adapter<CartAdapter.CartViewHolder> {
    private Context context;
    private List<Product> cartProducts;


    private CartViewModel cartViewModel;

    public CartAdapter(List<Product> cartProducts, Context context, CartViewModel cartViewModel) {
        this.context = context;
        this.cartProducts = cartProducts;
        this.cartViewModel = cartViewModel;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemCart = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(itemCart);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        Product cartProduct = cartProducts.get(position);
        holder.bind(cartProduct);


        holder.productPrice.setText(String.valueOf(cartProduct.price * cartProduct.quantity + " " + "₽"));
        holder.productDescription.setText(cartProduct.description);
        holder.productQuantity.setText(String.valueOf(cartProduct.quantity));

        String imageUrl = cartProduct.image;


        Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.product_placeholder)
                .into(holder.imageProduct);
    }

    @Override
    public int getItemCount() {
        return cartProducts.size();
    }

    public class CartViewHolder extends RecyclerView.ViewHolder{

        ImageButton btnIncrease, btnDecrease ;
        ImageButton btnDelete;
        TextView productPrice, productDescription, productQuantity, cartQuantity;
        ImageView imageProduct;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);


            imageProduct = itemView.findViewById(R.id.imageProduct);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            productPrice = itemView.findViewById(R.id.textPrice);
            productDescription = itemView.findViewById(R.id.textDesc);
            productQuantity = itemView.findViewById(R.id.textQuantity);
            btnIncrease = itemView.findViewById(R.id.btnIncrease);
            btnDecrease = itemView.findViewById(R.id.btnDecrease);
            cartQuantity = itemView.findViewById(R.id.textQuantity);
        }


        public void bind(Product product){

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ProductNavigator.open(context, product, imageProduct);
                }
            });




            btnDelete.setOnClickListener(v -> {
                cartViewModel.removeFromCart(product);
                notifyDataSetChanged();
            });

            btnIncrease.setOnClickListener(v -> {
                cartViewModel.increaseProductQuantity(product);
            });

            btnDecrease.setOnClickListener(v -> {
                cartViewModel.decreaseProductQuantity(product);
            });


        }

    }

    @SuppressLint("NotifyDataSetChanged")
    public void setCart(List<Product> cartProducts) {
        this.cartProducts = new ArrayList<>(cartProducts);
        notifyDataSetChanged();
    }
}
