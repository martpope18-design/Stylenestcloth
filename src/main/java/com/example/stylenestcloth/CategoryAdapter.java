package com.example.stylenestcloth;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenestcloth.databinding.ItemCategoryBinding;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private final List<String> categories;
    private final OnCategoryClickListener listener;
    private final Map<String, String> categoryImages = new HashMap<>();

    public interface OnCategoryClickListener {
        void onCategoryClick(String category);
    }

    public CategoryAdapter(List<String> categories, OnCategoryClickListener listener) {
        this.categories = categories;
        this.listener = listener;
        
        // High-quality vertical category cover images
        categoryImages.put("Shoes", "https://images.unsplash.com/photo-1542291026-7eec264c27ff");
        categoryImages.put("Trousers", "https://images.unsplash.com/photo-1473966968600-fa801b869a1a");
        categoryImages.put("Dresses", "https://images.unsplash.com/photo-1572804013307-a9a11d980335");
        categoryImages.put("Shirts", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab");
        categoryImages.put("Accessories", "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f");
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryBinding binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new CategoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        holder.bind(categories.get(position));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    class CategoryViewHolder extends RecyclerView.ViewHolder {
        private final ItemCategoryBinding binding;

        public CategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(String category) {
            binding.tvCategoryName.setText(category.toUpperCase());
            
            String imageUrl = categoryImages.get(category);
            if (imageUrl != null) {
                Glide.with(binding.ivCategoryBg.getContext())
                        .load(imageUrl)
                        .centerCrop()
                        .into(binding.ivCategoryBg);
            }

            binding.getRoot().setOnClickListener(v -> listener.onCategoryClick(category));
        }
    }
}