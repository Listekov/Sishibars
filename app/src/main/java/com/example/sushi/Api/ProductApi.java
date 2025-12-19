package com.example.sushi.Api;

import com.example.sushi.Model.Product;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductApi {
    @GET("product.json")
    Call<List<Product>> getProducts();
}