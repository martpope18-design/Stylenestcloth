package com.example.stylenestcloth;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenestcloth.databinding.ItemCategoryCircularBinding;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HomeCategoryAdapter extends RecyclerView.Adapter<HomeCategoryAdapter.ViewHolder> {

    private final List<String> categories;
    private final OnCategoryClickListener listener;
    private final Map<String, String> categoryImages = new HashMap<>();

    public interface OnCategoryClickListener {
        void onCategoryClick(String category);
    }

    public HomeCategoryAdapter(List<String> categories, OnCategoryClickListener listener) {
        this.categories = categories;
        this.listener = listener;

        // Corrected mapping for GenZ visual choices
        categoryImages.put("Shoes", "https://images.unsplash.com/photo-1542291026-7eec264c27ff");
        categoryImages.put("Trousers", "https://images.unsplash.com/photo-1473966968600-fa801b869a1a");
        categoryImages.put("Dresses", "https://images.unsplash.com/photo-1572804013307-a9a11d980335");
        categoryImages.put("Shirts", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab");
        categoryImages.put("Accessories", "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f");
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryCircularBinding binding = ItemCategoryCircularBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String category = categories.get(position);
        holder.binding.tvCategoryTitle.setText(category);
        
        String imageUrl = categoryImages.get(category);
        if (imageUrl != null) {
            Glide.with(holder.binding.ivCategoryIcon.getContext())
                    .load(imageUrl)
                    .centerCrop()
                    .into(holder.binding.ivCategoryIcon);
        }

        holder.itemView.setOnClickListener(v -> listener.onCategoryClick(category));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ItemCategoryCircularBinding binding;
        ViewHolder(ItemCategoryCircularBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}