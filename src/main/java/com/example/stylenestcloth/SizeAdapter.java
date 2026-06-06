package com.example.stylenestcloth;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.stylenestcloth.databinding.ItemSizeChipBinding;
import java.util.List;

public class SizeAdapter extends RecyclerView.Adapter<SizeAdapter.SizeViewHolder> {

    private final List<String> sizes;
    private int selectedPosition = -1;

    public SizeAdapter(List<String> sizes) {
        this.sizes = sizes;
    }

    @NonNull
    @Override
    public SizeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemSizeChipBinding binding = ItemSizeChipBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new SizeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull SizeViewHolder holder, int position) {
        String size = sizes.get(position);
        holder.binding.tvSizeValue.setText(size);

        if (selectedPosition == position) {
            holder.binding.cvSizeRoot.setStrokeColor(Color.BLACK);
            holder.binding.cvSizeRoot.setCardBackgroundColor(Color.BLACK);
            holder.binding.tvSizeValue.setTextColor(Color.WHITE);
        } else {
            holder.binding.cvSizeRoot.setStrokeColor(Color.parseColor("#F5F5F5"));
            holder.binding.cvSizeRoot.setCardBackgroundColor(Color.WHITE);
            holder.binding.tvSizeValue.setTextColor(Color.BLACK);
        }

        holder.itemView.setOnClickListener(v -> {
            int previousPosition = selectedPosition;
            selectedPosition = holder.getAdapterPosition();
            notifyItemChanged(previousPosition);
            notifyItemChanged(selectedPosition);
        });
    }

    @Override
    public int getItemCount() {
        return sizes.size();
    }

    public String getSelectedSize() {
        if (selectedPosition != -1) {
            return sizes.get(selectedPosition);
        }
        return null;
    }

    static class SizeViewHolder extends RecyclerView.ViewHolder {
        final ItemSizeChipBinding binding;
        SizeViewHolder(ItemSizeChipBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}