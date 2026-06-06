package com.example.stylenestcloth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.stylenestcloth.databinding.FragmentCheckoutBinding;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CheckoutFragment extends Fragment {
    private FragmentCheckoutBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCheckoutBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnPlaceOrder.setOnClickListener(v -> {
            AppDatabase db = AppDatabase.getDatabase(getContext());
            
            // Observe once to get current cart items and calculate total
            db.cartDao().getCartItems().observe(getViewLifecycleOwner(), cartItems -> {
                if (cartItems != null && !cartItems.isEmpty()) {
                    double total = 0;
                    for (CartItem item : cartItems) {
                        total += item.getPrice() * item.getQuantity();
                    }
                    
                    final double finalTotal = total;
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        String date = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(new Date());
                        Order order = new Order(date, finalTotal, "Processing");
                        
                        db.orderDao().insert(order);
                        db.cartDao().clearCart();
                        
                        getActivity().runOnUiThread(() -> {
                            Toast.makeText(getContext(), "Order of KES " + String.format("%.2f", finalTotal) + " placed successfully!", Toast.LENGTH_LONG).show();
                            Navigation.findNavController(view).navigate(R.id.navigation_home);
                        });
                    });
                    
                    // Remove observer after handling to prevent multiple triggers
                    db.cartDao().getCartItems().removeObservers(getViewLifecycleOwner());
                }
            });
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}