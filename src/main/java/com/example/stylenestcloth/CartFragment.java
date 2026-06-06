package com.example.stylenestcloth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.stylenestcloth.databinding.FragmentCartBinding;

import java.util.List;

public class CartFragment extends Fragment {
    private FragmentCartBinding binding;
    private CartAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCartBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new CartAdapter(item -> {
            AppDatabase.databaseWriteExecutor.execute(() -> {
                AppDatabase.getDatabase(getContext()).cartDao().deleteCartItem(item);
            });
        });

        binding.rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCartItems.setAdapter(adapter);

        AppDatabase.getDatabase(getContext()).cartDao().getCartItems().observe(getViewLifecycleOwner(), items -> {
            adapter.setCartItems(items);
            calculateTotal(items);
            binding.btnCheckout.setEnabled(items != null && !items.isEmpty());
        });

        binding.btnCheckout.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.checkoutFragment);
        });
    }

    private void calculateTotal(List<CartItem> items) {
        double total = 0;
        if (items != null) {
            for (CartItem item : items) {
                total += item.getPrice() * item.getQuantity();
            }
        }
        binding.tvTotalPrice.setText(String.format("KES %.2f", total));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}