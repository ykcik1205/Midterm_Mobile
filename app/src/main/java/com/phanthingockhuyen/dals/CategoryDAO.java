package com.phanthingockhuyen.dals;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.phanthingockhuyen.models.Category;

import java.util.List;

public class CategoryDAO {
    private SQLiteDatabase database;
    private static final String DATABASE_NAME = "K234111435.sqlite";

    public CategoryDAO(Context context) {
        String dbPath = context.getDatabasePath(DATABASE_NAME).getPath();
        database = SQLiteDatabase.openDatabase(dbPath, null, SQLiteDatabase.OPEN_READWRITE);
    }

    public void insertCategories(List<Category> categories) {
        database.beginTransaction();
        try {
            for (Category category : categories) {
                ContentValues values = new ContentValues();
                values.put("category_id", category.getCategory_id());
                values.put("category_name", category.getCategory_name());
                values.put("category_url", category.getCategory_url());
                
                database.insertWithOnConflict("Category", null, values, SQLiteDatabase.CONFLICT_REPLACE);
            }
            database.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e("CategoryDAO", "Error inserting categories: " + e.getMessage());
        } finally {
            database.endTransaction();
        }
    }

    public List<Category> getAllCategories() {
        List<Category> categories = new java.util.ArrayList<>();
        android.database.Cursor cursor = database.query("Category", null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Category category = new Category();
                category.setCategory_id(cursor.getInt(cursor.getColumnIndexOrThrow("category_id")));
                category.setCategory_name(cursor.getString(cursor.getColumnIndexOrThrow("category_name")));
                category.setCategory_url(cursor.getString(cursor.getColumnIndexOrThrow("category_url")));
                categories.add(category);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return categories;
    }

    public void close() {
        if (database != null && database.isOpen()) {
            database.close();
        }
    }
}
