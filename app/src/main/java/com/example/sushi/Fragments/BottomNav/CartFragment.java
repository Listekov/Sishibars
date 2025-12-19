package com.example.sushi.Fragments.BottomNav;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.sushi.Adapter.CartAdapter;
import com.example.sushi.Model.Product;
import com.example.sushi.ViewModels.CartViewModel;
import com.example.sushi.databinding.FragmentCartBinding;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    private FragmentCartBinding binding;

    private CartAdapter adapter;
    private CartViewModel cartViewModel;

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

        binding = FragmentCartBinding.inflate(inflater, container, false);

        binding.recyclerCart.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CartAdapter(new ArrayList<>(), getContext(), cartViewModel);
        binding.recyclerCart.setAdapter(adapter);


        cartViewModel.getCart().observe(getViewLifecycleOwner(), products -> {
            adapter.setCart(products);
        });



        cartViewModel.getCart().observe(getViewLifecycleOwner(), this::updateUI);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void updateUI(List<Product> products) {
        if (products.isEmpty()) {
            showEmptyState();
        } else {
            showCartList(products);
        }

        if (adapter != null) {
            adapter.setCart(products);
        }
    }

    private void showEmptyState() {
        if (binding != null && cartViewModel.getCart().getValue().isEmpty()) {
            binding.recyclerCart.setVisibility(View.GONE);
            binding.emptyState.setVisibility(View.VISIBLE);
        }
    }

    private void showCartList(List<Product> products) {
        if (binding != null) {
            binding.recyclerCart.setVisibility(View.VISIBLE);
            binding.emptyState.setVisibility(View.GONE);
        }
    }
}