package com.example.sushi;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.sushi.Model.Product;
import com.example.sushi.ViewModels.CartViewModel;
import com.example.sushi.databinding.ActivityProductPageBinding;

import java.util.HashMap;
import java.util.Map;

public class ProductPage extends AppCompatActivity {

    private CartViewModel cartViewModel;
    private Product product;
    private int productId;
    private Map<String, Double> nutritionPer100g;

    private ActivityProductPageBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProductPageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        cartViewModel = new ViewModelProvider(this).get(CartViewModel.class);

        String title = getIntent().getStringExtra("productTitle");
        String description = getIntent().getStringExtra("productFullDesc");
        int price = getIntent().getIntExtra("productPrice", 0);
        String imageUrl = getIntent().getStringExtra("image_url");
        String category = getIntent().getStringExtra("productCategory");
        productId = getIntent().getIntExtra("productId", 0);
        Bundle nutritionBundle = getIntent().getBundleExtra("productNutrition");

        if (productId != 0) {
            product = new Product();
            product.id = productId;
            product.title = title != null ? title : "";
            product.fullDescription = description != null ? description : "";
            product.price = price;
            product.image = imageUrl;
            product.category = category;
        }

        if (nutritionBundle != null) {
            nutritionPer100g = new HashMap<>();
            for (String key : nutritionBundle.keySet()) {
                Object value = nutritionBundle.get(key);
                try {
                    nutritionPer100g.put(key, Double.parseDouble(String.valueOf(value)));
                } catch (Exception ignored) {
                }
            }
            product.nutritionPer100g = nutritionPer100g;
        }

        binding.productDescription.setText(description != null ? description : "");
        binding.productDescription.setTextSize(16);
        binding.productPrice.setText(price + " ₽");
        binding.productCategory.setText(category != null ? category : "");

        if (imageUrl != null && !imageUrl.isEmpty()) {
            Glide.with(this)
                    .load(imageUrl)
                    .placeholder(R.drawable.product_placeholder)
                    .error(R.drawable.product_placeholder)
                    .into(binding.productImage);
        } else {
            binding.productImage.setImageResource(R.drawable.product_placeholder);
        }

        binding.btnBack.setOnClickListener(v -> finish());

        setupCartButton();
        showProductNutrition();
    }

    private void setupCartButton() {
        binding.btnAddToCart.setOnClickListener(v -> {
            if (product != null) {
                cartViewModel.toggleCart(product);
                updateCartButton();
            }
        });
    }

    private void updateCartButton() {
        if (product == null) return;

        boolean inCart = cartViewModel.inCart(product);

        if (inCart) {
            binding.btnAddToCart.setText("В корзине");
            binding.btnAddToCart.setBackgroundTintList(
                    ColorStateList.valueOf(ContextCompat.getColor(this, R.color.green))
            );
        } else {
            binding.btnAddToCart.setText("Добавить в корзину");
            binding.btnAddToCart.setBackgroundTintList(
                    ColorStateList.valueOf(ContextCompat.getColor(this, R.color.cartBtnBg))
            );
        }
    }

    private void showProductNutrition() {
        if (nutritionPer100g == null || binding.nutritionContainer == null) return;

        binding.nutritionContainer.removeAllViews();

        for (Map.Entry<String, Double> entry : nutritionPer100g.entrySet()) {

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));

            TextView keyView = new TextView(this);
            keyView.setLayoutParams(new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0.4f));
            keyView.setText(entry.getKey());
            keyView.setTextSize(16);
            keyView.setTextColor(ContextCompat.getColor(this, R.color.Text));
            keyView.setPadding(40,0,0,0);

            TextView valueView = new TextView(this);
            valueView.setLayoutParams(new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 0.6f));
            valueView.setText(String.valueOf(entry.getValue()));
            valueView.setTextSize(16);
            valueView.setTextColor(ContextCompat.getColor(this, R.color.Text));
            valueView.setPadding(20, 0, 0, 0);

            row.addView(keyView);
            row.addView(valueView);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 8, 0, 8);
            row.setLayoutParams(params);

            binding.nutritionContainer.addView(row);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartButton();
    }
}
