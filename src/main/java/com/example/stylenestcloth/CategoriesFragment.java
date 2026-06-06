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
import com.example.stylenestcloth.databinding.FragmentCategoriesBinding;
import java.util.Arrays;
import java.util.List;

public class CategoriesFragment extends Fragment {
    private FragmentCategoriesBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCategoriesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Vertical categories as requested
        List<String> categories = Arrays.asList("Shoes", "Trousers", "Dresses", "Shirts", "Accessories");
        
        CategoryAdapter adapter = new CategoryAdapter(categories, category -> {
            Bundle args = new Bundle();
            args.putString("category", category);
            // Reusing HomeFragment as Product List for simplicity
            Navigation.findNavController(view).navigate(R.id.navigation_home, args);
        });

        // Set to vertical list
        binding.rvCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCategories.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}