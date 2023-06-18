package com.codespear.wisequotes;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoriesAdapter extends RecyclerView.Adapter<CategoriesAdapter.ViewHolder> {
    private final Context context;
    private final List<Category> categoriesList;
    public CategoriesAdapter(Context context, List<Category> list) {
        this.context = context;
        this.categoriesList = list;
    }


    @NonNull
    public CategoriesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false);
        return new CategoriesAdapter.ViewHolder(view);
    }

    public void onBindViewHolder(CategoriesAdapter.ViewHolder holder, int position) {
        final Category category = this.categoriesList.get(position);
        holder.option.setText(category.getText());
        holder.itemView.setBackgroundColor(Color.parseColor(category.getColor()));
        holder.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(CategoriesAdapter.this.context, QuotesActivity.class);
            intent.putExtra("option", category.getId());
            CategoriesAdapter.this.context.startActivity(intent);
        });
    }

    public int getItemCount() {
        return this.categoriesList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView option;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.option = itemView.findViewById(R.id.options_title);
        }
    }
}
