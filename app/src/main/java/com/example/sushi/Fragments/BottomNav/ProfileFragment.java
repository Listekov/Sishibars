package com.example.sushi.Fragments.BottomNav;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.sushi.LoginActivity;
import com.example.sushi.RegisterActivity;
import com.example.sushi.databinding.FragmentProfileBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding binding;
    private FirebaseAuth mAuth;

    private FirebaseDatabase database;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);

        database = FirebaseDatabase.getInstance("https://e-store-3c9cc-default-rtdb.europe-west1.firebasedatabase.app/");

        mAuth = FirebaseAuth.getInstance();

        binding.btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mAuth.signOut();
                Toast.makeText(getActivity(), "Вы выщли из аккаунта", Toast.LENGTH_LONG).show();

                if(getActivity() != null){
                   updateProfileState();
                }

            }
        });

        binding.btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), RegisterActivity.class));
            }
        });
        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getActivity(), LoginActivity.class));
            }
        });

        updateProfileState();
        loadUserInfo();
        return binding.getRoot();
    }


    private void loadUserInfo(){
        database.getReference().child("Users").child(FirebaseAuth.getInstance().getCurrentUser().getUid())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot != null && snapshot.exists()) {
                            String username = String.valueOf(snapshot.child("username").getValue());
                            String userEmail = String.valueOf(snapshot.child("email").getValue());

                            binding.userName.setText(username);
                            binding.userEmail.setText(userEmail);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
    }

    public void updateProfileState(){
        if (mAuth.getCurrentUser() != null){
            binding.layoutLoggedIn.setVisibility(View.VISIBLE);
            binding.layoutGuest.setVisibility(View.GONE);
        }else {
            binding.layoutGuest.setVisibility(View.VISIBLE);
            binding.layoutLoggedIn.setVisibility(View.GONE);
        }
    }
}
