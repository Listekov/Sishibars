package com.example.sushi.Fragments.BottomNav;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.sushi.Adapter.ProductAdapter;
import com.example.sushi.Api.ApiClient;
import com.example.sushi.Model.Product;
import com.example.sushi.ViewModels.CartViewModel;
import com.example.sushi.databinding.FragmentHomeBinding;
import com.google.gson.Gson;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

public class HomeFragment extends Fragment{

    private FragmentHomeBinding binding;

    private CartViewModel cartViewModel;
    private ProductAdapter adapter;

    private List<Product> allProducts = new ArrayList<>();

    private static final String URL = "https://raw.githubusercontent.com/Listekov/brshAPI/refs/heads/main/products.json";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        cartViewModel = new ViewModelProvider(requireActivity()).get(CartViewModel.class);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);


        binding.recyclerProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new ProductAdapter(getContext(), new ArrayList<>(),cartViewModel);
        binding.recyclerProducts.setAdapter(adapter);

        binding.search.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String Text) {
                filterProducts(Text);
                return true;
            }
        });

        return binding.getRoot();
    }

    private void filterProducts(String query) {
        List<Product> filteredProducts = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            filteredProducts.addAll(allProducts);
        } else {
            String searchText = query.toLowerCase().trim();
            for (Product product : allProducts) {
                String name = product.title != null ? product.title.toLowerCase().trim() : "";
                String description = product.description != null ? product.description.toLowerCase().trim() : "";
                String price = product.price != 0 ? String.valueOf(product.price).toLowerCase().trim() : "";
                if (name.contains(searchText) || description.contains(searchText) || price.contains(searchText)) {
                    filteredProducts.add(product);
                }
            }
        }

        adapter.setProducts(filteredProducts);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        cartViewModel.getCart().observe(getViewLifecycleOwner(), cartList -> {
            if (adapter != null){
                adapter.notifyDataSetChanged();
            }
        });

        loadProducts();
    }

    private void loadProducts() {

        ApiClient.getJson(URL, new Callback() {
            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String json = response.body().string();

                    Product[] productsArray = new Gson().fromJson(json, Product[].class);

                    requireActivity().runOnUiThread(() -> {
                        allProducts.clear();
                        allProducts.addAll(Arrays.asList(productsArray));
                        adapter.setProducts(allProducts);
                    });
                }
            }

            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("HomeFragment", "Failed to load products", e);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}