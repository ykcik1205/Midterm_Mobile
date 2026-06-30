package com.phanthingockhuyen.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.phanthingockhuyen.k234111435.R;
import com.phanthingockhuyen.models.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;

    public ProductAdapter(List<Product> productList) {
        this.productList = productList;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvProductName.setText(product.getProduct_name());
        holder.tvOriginalPrice.setText(String.format("%,.0fđ", product.getOriginal_price()));
        holder.tvPromotionalPrice.setText(String.format("%,.0fđ", product.getPromotional_price()));
        holder.tvRating.setText("Rating: " + product.getRating());
        
        // Note: For image loading from URL, you should normally use Glide or Picasso.
        // For this example, we'll leave it as default or you can implement a basic loader.
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public void addProducts(List<Product> newProducts) {
        int startPos = productList.size();
        productList.addAll(newProducts);
        notifyItemRangeInserted(startPos, newProducts.size());
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvProductName, tvOriginalPrice, tvPromotionalPrice, tvRating;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvOriginalPrice = itemView.findViewById(R.id.tvOriginalPrice);
            tvPromotionalPrice = itemView.findViewById(R.id.tvPromotionalPrice);
            tvRating = itemView.findViewById(R.id.tvRating);
        }
    }
}
