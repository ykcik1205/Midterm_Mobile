package com.phanthingockhuyen.k234111435;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.phanthingockhuyen.adapters.CategoryAdapter;
import com.phanthingockhuyen.dals.CategoryDAO;
import com.phanthingockhuyen.models.Category;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CategoryActivity extends AppCompatActivity {

    private ListView lvCategory;
    private CategoryAdapter adapter;
    private List<Category> categoryList;
    private CategoryDAO categoryDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        lvCategory = findViewById(R.id.lvCategory);
        categoryDAO = new CategoryDAO(this);
        categoryList = new ArrayList<>();
        
        // Thiết lập Adapter ban đầu (rỗng)
        adapter = new CategoryAdapter(this, R.layout.item_category, categoryList);
        lvCategory.setAdapter(adapter);

        // Thực hiện quét dữ liệu từ Tiki
        scrapeTikiCategories();
    }

    private void scrapeTikiCategories() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            String apiUrl = "https://api.tiki.vn/raiden/v2/menu-config?platform=desktop";
            try {
                // 1. Gọi API lấy JSON
                URL url = new URL(apiUrl);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setRequestProperty("User-Agent", "Mozilla/5.0");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();

                // 2. Phân tích JSON (Scraping)
                JSONObject jsonObject = new JSONObject(response.toString());
                JSONArray items = jsonObject.getJSONObject("menu_block").getJSONArray("items");
                
                List<Category> newCategories = new ArrayList<>();
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.getJSONObject(i);
                    String name = item.getString("text");
                    String link = item.getString("link");
                    
                    // Trích xuất ID từ link (ví dụ: .../c8322 -> 8322)
                    int id = 0;
                    if (link.contains("/c")) {
                        String idStr = link.substring(link.lastIndexOf("/c") + 2);
                        try {
                            id = Integer.parseInt(idStr);
                        } catch (NumberFormatException e) {
                            id = i + 1000; // Backup ID nếu ko parse được
                        }
                    }

                    if (id > 0) {
                        newCategories.add(new Category(id, name, link));
                    }
                }

                // 3. Vòng lặp INSERT vào SQLite (Question 2 Requirement)
                categoryDAO.insertCategories(newCategories);

                // 4. Cập nhật UI
                runOnUiThread(() -> {
                    categoryList.clear();
                    categoryList.addAll(newCategories);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(CategoryActivity.this, "Đã quét và lưu " + newCategories.size() + " danh mục!", Toast.LENGTH_LONG).show();
                });

            } catch (Exception e) {
                Log.e("SCRAPER_ERROR", "Lỗi: " + e.getMessage());
                runOnUiThread(() -> Toast.makeText(CategoryActivity.this, "Lỗi khi quét dữ liệu!", Toast.LENGTH_SHORT).show());
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (categoryDAO != null) categoryDAO.close();
    }
}
