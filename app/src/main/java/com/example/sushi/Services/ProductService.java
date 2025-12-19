package com.example.sushi.Services;

import com.example.sushi.Api.ProductApi;
import com.example.sushi.Model.Product;
import android.util.Log;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class ProductService {

    private static final String BASE_URL =  "https://raw.githubusercontent.com/Listekov/brshAPI/refs/heads/main/products.json";
    private final ProductApi productApi;

    public ProductService() {
        String baseUrl = System.getProperty("VITE_PRODUCT_URL");
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = BASE_URL;
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        productApi = retrofit.create(ProductApi.class);
    }

    public List<Product> getProductsSync() {
        try {
            retrofit2.Response<List<Product>> response = productApi.getProducts().execute();

            if (response.isSuccessful()) {
                return response.body();
            } else {
                Log.e("ProductService", "HTTP error! status: " + response.code());
                return Collections.emptyList();
            }
        } catch (IOException error) {
            Log.e("ProductService", "Ошибка при загрузке product.json:", error);
            return Collections.emptyList();
        }
    }

    public ProductApi getProductApi() {
        return productApi;
    }
}