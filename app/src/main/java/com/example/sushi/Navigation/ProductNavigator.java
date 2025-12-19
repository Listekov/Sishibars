package com.example.sushi.Navigation;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.sushi.Model.Product;
import com.example.sushi.ProductPage;

import java.util.Map;

    public class ProductNavigator {

        public static void open(
                Context context,
                Product product,
                View sharedImageView
        ) {
            Intent intent = new Intent(context, ProductPage.class);

            if (product == null) return;



            intent.putExtra("productId", product.id);
            intent.putExtra("productTitle", product.title);
            intent.putExtra("productDescription", product.description);
            intent.putExtra("productPrice", product.price);
            intent.putExtra("productCategory", product.category);
            intent.putExtra("productFullDesc", product.fullDescription);


            if (product.nutritionPer100g != null) {
                Bundle nutrition = new Bundle();
                for (Map.Entry<String, Double> entry : product.nutritionPer100g.entrySet()) {
                    nutrition.putString(entry.getKey(), String.valueOf(entry.getValue()));
                }
                intent.putExtra("productNutrition", nutrition);
            }

            if (product.image != null && !product.image.isEmpty()) {
                intent.putExtra("image_url", product.image);
            }

            if (context instanceof Activity && sharedImageView != null) {
                ActivityOptions options =
                        ActivityOptions.makeSceneTransitionAnimation(
                                (Activity) context,
                                sharedImageView,
                                "productImage"
                        );
                context.startActivity(intent, options.toBundle());
            } else {
                context.startActivity(intent);
            }
        }
    }


