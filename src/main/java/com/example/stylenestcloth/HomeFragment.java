package com.example.stylenestcloth;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.Glide;
import com.example.stylenestcloth.databinding.FragmentHomeBinding;
import java.util.Arrays;
import java.util.List;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private ProductAdapter productAdapter;
    private HomeCategoryAdapter categoryAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Setup Hero Banner Image
        Glide.with(this)
                .load("https://images.unsplash.com/photo-1539106604-2428318e4238")
                .centerCrop()
                .into(binding.ivHero);

        // 2. Setup Categories Horizontal List
        List<String> categories = Arrays.asList("Shoes", "Trousers", "Dresses", "Shirts", "Accessories");
        categoryAdapter = new HomeCategoryAdapter(categories, category -> {
            loadProducts(category, null);
            binding.tvTitle.setText("StyleNest: " + category);
        });
        binding.rvCategoriesHorizontal.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvCategoriesHorizontal.setAdapter(categoryAdapter);

        // 3. Setup Featured Products Grid
        productAdapter = new ProductAdapter(product -> {
            Bundle args = new Bundle();
            args.putInt("productId", product.getId());
            Navigation.findNavController(view).navigate(R.id.productDetailFragment, args);
        });
        binding.rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvProducts.setAdapter(productAdapter);
        binding.rvProducts.setNestedScrollingEnabled(false);

        // 4. Search Functionality
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                loadProducts(null, s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 5. Load Initial Data
        String selectedCategory = getArguments() != null ? getArguments().getString("category") : null;
        loadProducts(selectedCategory, null);
        if (selectedCategory != null) binding.tvTitle.setText("StyleNest: " + selectedCategory);

        // 6. Navigation
        binding.fabAdmin.setOnClickListener(v -> Navigation.findNavController(view).navigate(R.id.adminFragment));
        binding.tvSeeAll.setOnClickListener(v -> Navigation.findNavController(view).navigate(R.id.navigation_categories));
    }

    private void loadProducts(String category, String query) {
        ProductDao productDao = AppDatabase.getDatabase(getContext()).productDao();
        LiveData<List<Product>> productsLiveData;

        if (query != null && !query.isEmpty()) {
            productsLiveData = productDao.searchProducts("%" + query + "%");
        } else if (category != null) {
            productsLiveData = productDao.getProductsByCategory(category);
        } else {
            productsLiveData = productDao.getAllProducts();
        }

        productsLiveData.observe(getViewLifecycleOwner(), products -> {
            productAdapter.setProducts(products);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}