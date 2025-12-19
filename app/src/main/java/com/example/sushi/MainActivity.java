package com.example.sushi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.os.Bundle;


import com.example.sushi.Fragments.BottomNav.CartFragment;
import com.example.sushi.Fragments.BottomNav.HomeFragment;
import com.example.sushi.Fragments.BottomNav.OrdersFragment;
import com.example.sushi.Fragments.BottomNav.ProfileFragment;
import com.example.sushi.databinding.ActivityMainBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private Map<String, Fragment> fragmentMap = new HashMap<>();
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        bottomNavigationView = binding.bottomNavigation;
        setupBottomNavigation();
        showFragment(HomeFragment.class.getSimpleName());
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            String tag = null;
            int itemId = item.getItemId();

            if (itemId == R.id.home) {
                tag = HomeFragment.class.getSimpleName();
            } else if (itemId == R.id.cart) {
                tag = CartFragment.class.getSimpleName();
            } else if (itemId == R.id.profile) {
                tag = ProfileFragment.class.getSimpleName();
            } else if (itemId == R.id.orders) {
                tag = OrdersFragment.class.getSimpleName();
            }

            if (tag != null) {
                showFragment(tag);
            }

            return true;
        });

    }

    private void showFragment(String tag) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();


        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment != null) {
                transaction.hide(fragment);
            }
        }


        Fragment fragment = fragmentManager.findFragmentByTag(tag);

        if (fragment == null) {
            fragment = getFragmentByTag(tag);
            transaction.add(R.id.fragment_container, fragment, tag);
        } else {
            transaction.show(fragment);
        }
        transaction.commit();
    }

    private Fragment getFragmentByTag(String tag) {
        if (fragmentMap.containsKey(tag)) {
            return fragmentMap.get(tag);
        }

        Fragment fragment = null;
        if (tag.equals(HomeFragment.class.getSimpleName())) {
            fragment = new HomeFragment();
        } else if (tag.equals(CartFragment.class.getSimpleName())) {
            fragment = new CartFragment();
        } else if (tag.equals(ProfileFragment.class.getSimpleName())) {
            fragment = new ProfileFragment();
        } else if (tag.equals(OrdersFragment.class.getSimpleName())) {
            fragment = new OrdersFragment();
        }

        if (fragment != null) {
            fragmentMap.put(tag, fragment);
        }

        return fragment;
    }
}