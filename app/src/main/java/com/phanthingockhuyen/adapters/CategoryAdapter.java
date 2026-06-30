package com.phanthingockhuyen.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.phanthingockhuyen.k234111435.R;
import com.phanthingockhuyen.models.Category;

import java.util.List;

public class CategoryAdapter extends ArrayAdapter<Category> {
    private Context context;
    private int resource;
    private List<Category> objects;

    public CategoryAdapter(@NonNull Context context, int resource, @NonNull List<Category> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        Category category = objects.get(position);
        TextView tvCategoryName = convertView.findViewById(R.id.tvCategoryName);
        TextView tvCategoryUrl = convertView.findViewById(R.id.tvCategoryUrl);

        if (category != null) {
            tvCategoryName.setText(category.getCategory_name());
            tvCategoryUrl.setText(category.getCategory_url());
        }

        return convertView;
    }
}
