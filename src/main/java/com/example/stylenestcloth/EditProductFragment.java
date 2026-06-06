package com.example.stylenestcloth;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.stylenestcloth.databinding.FragmentEditProductBinding;

public class EditProductFragment extends Fragment {
    private FragmentEditProductBinding binding;
    private int productId = -1;
    private Product existingProduct;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentEditProductBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Standardized Categories: Shoes, Trousers, Dresses, Shirts, Accessories
        String[] categories = new String[]{"Shoes", "Trousers", "Dresses", "Shirts", "Accessories"};
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, categories);
        binding.actvCategory.setAdapter(catAdapter);

        // Hide the audience dropdown as per latest requirement
        binding.actvAudience.setVisibility(View.GONE);
        if (binding.actvAudience.getParent() instanceof android.view.View) {
             View parent = (View) binding.actvAudience.getParent();
             if (parent.getParent() instanceof com.google.android.material.textfield.TextInputLayout) {
                 ((View)parent.getParent()).setVisibility(View.GONE);
             }
        }

        if (getArguments() != null) {
            productId = getArguments().getInt("productId", -1);
        }

        if (productId != -1) {
            binding.tvTitle.setText("Edit Product");
            AppDatabase.getDatabase(getContext()).productDao().getProductById(productId).observe(getViewLifecycleOwner(), product -> {
                if (product != null) {
                    existingProduct = product;
                    populateFields(product);
                }
            });
        } else {
            binding.tvTitle.setText("Add New Product");
        }

        binding.btnSave.setOnClickListener(v -> saveProduct());
    }

    private void populateFields(Product product) {
        binding.etProductName.setText(product.getName());
        binding.etDescription.setText(product.getDescription());
        binding.etPrice.setText(String.valueOf(product.getPrice()));
        binding.etImageUrl.setText(product.getImageUrl());
        binding.actvCategory.setText(product.getCategory(), false);
        binding.etSizes.setText(product.getSizes());
    }

    private void saveProduct() {
        String name = binding.etProductName.getText().toString();
        String description = binding.etDescription.getText().toString();
        String priceStr = binding.etPrice.getText().toString();
        String imageUrl = binding.etImageUrl.getText().toString();
        String category = binding.actvCategory.getText().toString();
        String sizes = binding.etSizes.getText().toString();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(priceStr) || TextUtils.isEmpty(category)) {
            Toast.makeText(getContext(), "Please fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid price format", Toast.LENGTH_SHORT).show();
            return;
        }

        if (productId != -1 && existingProduct != null) {
            existingProduct.setName(name);
            existingProduct.setDescription(description);
            existingProduct.setPrice(price);
            existingProduct.setImageUrl(imageUrl);
            existingProduct.setCategory(category);
            existingProduct.setSizes(sizes);

            AppDatabase.databaseWriteExecutor.execute(() -> {
                AppDatabase.getDatabase(getContext()).productDao().update(existingProduct);
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Product updated successfully", Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(getView()).navigateUp();
                });
            });
        } else {
            Product newProduct = new Product(name, description, price, imageUrl, category, sizes);
            AppDatabase.databaseWriteExecutor.execute(() -> {
                AppDatabase.getDatabase(getContext()).productDao().insert(newProduct);
                getActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "New product added to store", Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(getView()).navigateUp();
                });
            });
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}