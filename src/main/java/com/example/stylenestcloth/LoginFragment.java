package com.example.stylenestcloth;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.stylenestcloth.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {
    private FragmentLoginBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString();
            String password = binding.etPassword.getText().toString();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
                Toast.makeText(getContext(), "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simple mock login for prototype
            Toast.makeText(getContext(), "Welcome to StyleNest!", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigate(R.id.navigation_home);
        });

        binding.btnGoogle.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Google Login coming soon", Toast.LENGTH_SHORT).show();
        });

        binding.tvForgotPassword.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Reset link sent to your email", Toast.LENGTH_SHORT).show();
        });

        binding.tvSignUp.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.signUpFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}