package com.example.stylenestcloth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.stylenestcloth.databinding.FragmentAdminBinding;

public class AdminFragment extends Fragment {
    private FragmentAdminBinding binding;
    private AdminProductAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAdminBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        adapter = new AdminProductAdapter(new AdminProductAdapter.OnAdminProductClickListener() {
            @Override
            public void onEditClick(Product product) {
                Bundle args = new Bundle();
                args.putInt("productId", product.getId());
                Navigation.findNavController(view).navigate(R.id.editProductFragment, args);
            }

            @Override
            public void onDeleteClick(Product product) {
                showDeleteConfirmation(product);
            }
        });

        binding.rvAdminProducts.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvAdminProducts.setAdapter(adapter);

        AppDatabase.getDatabase(getContext()).productDao().getAllProducts().observe(getViewLifecycleOwner(), products -> {
            adapter.setProducts(products);
        });

        binding.fabAddProduct.setOnClickListener(v -> {
            Navigation.findNavController(view).navigate(R.id.editProductFragment);
        });
    }

    private void showDeleteConfirmation(Product product) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Product")
                .setMessage("Are you sure you want to remove '" + product.getName() + "' from the collection?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    AppDatabase.databaseWriteExecutor.execute(() -> {
                        AppDatabase.getDatabase(getContext()).productDao().delete(product);
                        getActivity().runOnUiThread(() -> 
                            Toast.makeText(getContext(), "Product removed", Toast.LENGTH_SHORT).show()
                        );
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}