package com.phanthingockhuyen.dals;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

public class OrderDAO {
    private SQLiteDatabase database;
    private static final String DATABASE_NAME = "K234111435.sqlite";

    public OrderDAO(Context context) {
        String dbPath = context.getDatabasePath(DATABASE_NAME).getPath();
        database = SQLiteDatabase.openDatabase(dbPath, null, SQLiteDatabase.OPEN_READWRITE);
    }

    /**
     * Question 7: Xử lý thanh toán (Checkout)
     * 1. Lưu thông tin vào bảng Orders
     * 2. Chuyển dữ liệu từ Cart sang OrderDetail
     * 3. Xóa dữ liệu cũ trong Cart
     */
    public boolean checkout(int userId) {
        database.beginTransaction();
        try {
            // 1. Tính tổng tiền từ giỏ hàng (Cart kết hợp với Product để lấy giá)
            double totalAmount = 0;
            String queryTotal = "SELECT SUM(c.quantity * p.promotional_price) " +
                                "FROM Cart c JOIN Product p ON c.product_id = p.product_id " +
                                "WHERE c.user_id = ?";
            Cursor cursorTotal = database.rawQuery(queryTotal, new String[]{String.valueOf(userId)});
            if (cursorTotal.moveToFirst()) {
                totalAmount = cursorTotal.getDouble(0);
            }
            cursorTotal.close();

            if (totalAmount <= 0) return false; // Giỏ hàng trống

            // 2. Thêm vào bảng Orders
            ContentValues orderValues = new ContentValues();
            orderValues.put("user_id", userId);
            orderValues.put("total_amount", totalAmount);
            orderValues.put("status", "Pending");
            // order_date sẽ tự động lấy CURRENT_TIMESTAMP theo schema
            long orderId = database.insert("Orders", null, orderValues);

            if (orderId == -1) return false;

            // 3. Chuyển dữ liệu từ Cart sang OrderDetails
            String queryCartItems = "SELECT c.product_id, c.quantity, p.promotional_price " +
                                    "FROM Cart c JOIN Product p ON c.product_id = p.product_id " +
                                    "WHERE c.user_id = ?";
            Cursor cursorItems = database.rawQuery(queryCartItems, new String[]{String.valueOf(userId)});
            
            while (cursorItems.moveToNext()) {
                ContentValues detailValues = new ContentValues();
                detailValues.put("order_id", orderId);
                detailValues.put("product_id", cursorItems.getInt(0));
                detailValues.put("quantity", cursorItems.getInt(1));
                detailValues.put("price_at_purchase", cursorItems.getDouble(2));
                database.insert("OrderDetails", null, detailValues);
            }
            cursorItems.close();

            // 4. Xóa dữ liệu trong Cart của User sau khi đã thanh toán
            database.delete("Cart", "user_id = ?", new String[]{String.valueOf(userId)});

            database.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            Log.e("OrderDAO", "Checkout error: " + e.getMessage());
            return false;
        } finally {
            database.endTransaction();
        }
    }

    public void close() {
        if (database != null && database.isOpen()) {
            database.close();
        }
    }
}
