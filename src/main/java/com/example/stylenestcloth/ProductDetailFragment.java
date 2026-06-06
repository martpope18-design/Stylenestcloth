package com.example.stylenestcloth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.stylenestcloth.databinding.FragmentProductDetailBinding;

import java.util.Arrays;
import java.util.List;

public class ProductDetailFragment extends Fragment {
    private FragmentProductDetailBinding binding;
    private Product currentProduct;
    private SizeAdapter sizeAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProductDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int productId = getArguments() != null ? getArguments().getInt("productId") : -1;

        if (productId != -1) {
            AppDatabase.getDatabase(getContext()).productDao().getProductById(productId).observe(getViewLifecycleOwner(), product -> {
                if (product != null) {
                    currentProduct = product;
                    binding.tvDetailName.setText(product.getName());
                    binding.tvDetailPrice.setText(String.format("KSh %,.0f", product.getPrice()));
                    binding.tvDetailDescription.setText(product.getDescription());
                    
                    // Setup sizes
                    List<String> sizeList = Arrays.asList(product.getSizes().split(","));
                    sizeAdapter = new SizeAdapter(sizeList);
                    binding.rvSizes.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                    binding.rvSizes.setAdapter(sizeAdapter);

                    Glide.with(this)
                            .load(product.getImageUrl())
                            .placeholder(android.R.drawable.ic_menu_gallery)
                            .centerCrop()
                            .into(binding.ivDetailImage);
                }
            });
        }

        binding.btnAddToCart.setOnClickListener(v -> {
            if (currentProduct != null) {
                String selectedSize = sizeAdapter.getSelectedSize();
                if (selectedSize == null) {
                    Toast.makeText(getContext(), "Please select a size", Toast.LENGTH_SHORT).show();
                    return;
                }

                CartItem cartItem = new CartItem(
                        currentProduct.getId(),
                        currentProduct.getName() + " (" + selectedSize + ")",
                        currentProduct.getPrice(),
                        1,
                        currentProduct.getImageUrl()
                );
                
                AppDatabase.databaseWriteExecutor.execute(() -> {
                    AppDatabase.getDatabase(getContext()).cartDao().addToCart(cartItem);
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(getContext(), "Added " + currentProduct.getName() + " to cart", Toast.LENGTH_SHORT).show();
                    });
                });
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}