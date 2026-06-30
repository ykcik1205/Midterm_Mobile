package com.phanthingockhuyen.dals;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.phanthingockhuyen.models.Product;

import java.util.List;

public class ProductDAO {
    private SQLiteDatabase database;
    private static final String DATABASE_NAME = "K234111435.sqlite";

    public ProductDAO(Context context) {
        String dbPath = context.getDatabasePath(DATABASE_NAME).getPath();
        database = SQLiteDatabase.openDatabase(dbPath, null, SQLiteDatabase.OPEN_READWRITE);
    }

    public void insertProducts(List<Product> products) {
        database.beginTransaction();
        try {
            for (Product product : products) {
                ContentValues values = new ContentValues();
                values.put("product_id", product.getProduct_id());
                values.put("product_name", product.getProduct_name());
                values.put("original_price", product.getOriginal_price());
                values.put("promotional_price", product.getPromotional_price());
                values.put("description", product.getDescription());
                values.put("image_url", product.getImage_url());
                values.put("rating", product.getRating());
                values.put("category_id", product.getCategory_id());
                
                database.insertWithOnConflict("Product", null, values, SQLiteDatabase.CONFLICT_REPLACE);
            }
            database.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e("ProductDAO", "Error inserting products: " + e.getMessage());
        } finally {
            database.endTransaction();
        }
    }

    public List<Product> getProductsPaged(int limit, int offset) {
        List<Product> products = new java.util.ArrayList<>();
        String query = "SELECT * FROM Product LIMIT ? OFFSET ?";
        android.database.Cursor cursor = database.rawQuery(query, new String[]{String.valueOf(limit), String.valueOf(offset)});
        
        if (cursor.moveToFirst()) {
            do {
                Product product = new Product();
                product.setProduct_id(cursor.getInt(cursor.getColumnIndexOrThrow("product_id")));
                product.setProduct_name(cursor.getString(cursor.getColumnIndexOrThrow("product_name")));
                product.setOriginal_price(cursor.getDouble(cursor.getColumnIndexOrThrow("original_price")));
                product.setPromotional_price(cursor.getDouble(cursor.getColumnIndexOrThrow("promotional_price")));
                product.setImage_url(cursor.getString(cursor.getColumnIndexOrThrow("image_url")));
                product.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow("rating")));
                product.setCategory_id(cursor.getInt(cursor.getColumnIndexOrThrow("category_id")));
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public List<Product> searchProducts(String keyword, double minPrice, double maxPrice) {
        List<Product> products = new java.util.ArrayList<>();
        String query = "SELECT * FROM Product WHERE product_name LIKE ? AND promotional_price BETWEEN ? AND ?";
        String[] selectionArgs = new String[]{"%" + keyword + "%", String.valueOf(minPrice), String.valueOf(maxPrice)};
        
        android.database.Cursor cursor = database.rawQuery(query, selectionArgs);
        
        if (cursor.moveToFirst()) {
            do {
                Product product = new Product();
                product.setProduct_id(cursor.getInt(cursor.getColumnIndexOrThrow("product_id")));
                product.setProduct_name(cursor.getString(cursor.getColumnIndexOrThrow("product_name")));
                product.setOriginal_price(cursor.getDouble(cursor.getColumnIndexOrThrow("original_price")));
                product.setPromotional_price(cursor.getDouble(cursor.getColumnIndexOrThrow("promotional_price")));
                product.setImage_url(cursor.getString(cursor.getColumnIndexOrThrow("image_url")));
                product.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow("rating")));
                product.setCategory_id(cursor.getInt(cursor.getColumnIndexOrThrow("category_id")));
                products.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public void close() {
        if (database != null && database.isOpen()) {
            database.close();
        }
    }
}
