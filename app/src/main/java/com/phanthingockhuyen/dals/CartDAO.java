package com.phanthingockhuyen.dals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.phanthingockhuyen.models.Cart;

import java.util.ArrayList;
import java.util.List;

public class CartDAO {
    private SQLiteDatabase database;
    private static final String DATABASE_NAME = "K234111435.sqlite";
    private static final String TABLE_NAME = "Cart";

    public CartDAO(Context context) {
        String dbPath = context.getDatabasePath(DATABASE_NAME).getPath();
        database = SQLiteDatabase.openDatabase(dbPath, null, SQLiteDatabase.OPEN_READWRITE);
    }

    // Question 6: Thêm vào giỏ hàng hoặc cập nhật số lượng nếu đã tồn tại
    public void addToCart(int userId, int productId, int quantity) {
        // Kiểm tra xem sản phẩm đã có trong giỏ hàng của user này chưa
        Cursor cursor = database.query(TABLE_NAME, null, 
                "user_id = ? AND product_id = ?", 
                new String[]{String.valueOf(userId), String.valueOf(productId)}, 
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            // Đã tồn tại -> UPDATE số lượng
            int currentQty = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
            int cartId = cursor.getInt(cursor.getColumnIndexOrThrow("cart_id"));
            
            updateQuantity(cartId, currentQty + quantity);
            cursor.close();
        } else {
            // Chưa tồn tại -> INSERT mới
            ContentValues values = new ContentValues();
            values.put("user_id", userId);
            values.put("product_id", productId);
            values.put("quantity", quantity);
            database.insert(TABLE_NAME, null, values);
            if (cursor != null) cursor.close();
        }
    }

    // Question 6: Cập nhật số lượng (Tăng/Giảm)
    public void updateQuantity(int cartId, int newQuantity) {
        if (newQuantity <= 0) {
            deleteFromCart(cartId);
        } else {
            ContentValues values = new ContentValues();
            values.put("quantity", newQuantity);
            database.update(TABLE_NAME, values, "cart_id = ?", new String[]{String.valueOf(cartId)});
        }
    }

    // Question 6: Xóa khỏi giỏ hàng
    public void deleteFromCart(int cartId) {
        database.delete(TABLE_NAME, "cart_id = ?", new String[]{String.valueOf(cartId)});
    }

    // Lấy danh sách giỏ hàng của một User
    public List<Cart> getCartByUser(int userId) {
        List<Cart> list = new ArrayList<>();
        Cursor cursor = database.query(TABLE_NAME, null, "user_id = ?", new String[]{String.valueOf(userId)}, null, null, null);
        
        if (cursor.moveToFirst()) {
            do {
                Cart cart = new Cart();
                cart.setCart_idd(cursor.getInt(cursor.getColumnIndexOrThrow("cart_id")));
                cart.setUser_ìd(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")));
                cart.setProduct_id(cursor.getInt(cursor.getColumnIndexOrThrow("product_id")));
                cart.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow("quantity")));
                list.add(cart);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void close() {
        if (database != null && database.isOpen()) {
            database.close();
        }
    }
}
