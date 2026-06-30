package com.phanthingockhuyen.k234111435;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.phanthingockhuyen.adapters.ProductAdapter;
import com.phanthingockhuyen.dals.ProductDAO;
import com.phanthingockhuyen.models.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProductActivity extends AppCompatActivity {

    private RecyclerView rvProducts;
    private ProductAdapter adapter;
    private ProductDAO productDAO;
    private List<Product> productList;

    private EditText edtSearch, edtMinPrice, edtMaxPrice;
    private Button btnSearch;
    
    private int currentPage = 0;
    private final int PAGE_SIZE = 10;
    private boolean isLoading = false;
    private boolean isLastPage = false;
    private boolean isSearching = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        initViews();
        productDAO = new ProductDAO(this);
        productList = new ArrayList<>();
        
        setupRecyclerView();
        loadNextPage();

        btnSearch.setOnClickListener(v -> performSearch());
    }

    private void initViews() {
        rvProducts = findViewById(R.id.rvProducts);
        edtSearch = findViewById(R.id.edtSearch);
        edtMinPrice = findViewById(R.id.edtMinPrice);
        edtMaxPrice = findViewById(R.id.edtMaxPrice);
        btnSearch = findViewById(R.id.btnSearch);
    }

    private void performSearch() {
        String keyword = edtSearch.getText().toString().trim();
        String minStr = edtMinPrice.getText().toString().trim();
        String maxStr = edtMaxPrice.getText().toString().trim();

        double minPrice = minStr.isEmpty() ? 0 : Double.parseDouble(minStr);
        double maxPrice = maxStr.isEmpty() ? Double.MAX_VALUE : Double.parseDouble(maxStr);

        isSearching = !keyword.isEmpty() || !minStr.isEmpty() || !maxStr.isEmpty();
        
        if (isSearching) {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                List<Product> results = productDAO.searchProducts(keyword, minPrice, maxPrice);
                runOnUiThread(() -> {
                    productList.clear();
                    productList.addAll(results);
                    adapter.notifyDataSetChanged();
                    isLastPage = true; // Disable infinite scroll during search results for simplicity
                });
            });
        } else {
            // Reset to default list if search is cleared
            currentPage = 0;
            isLastPage = false;
            productList.clear();
            adapter.notifyDataSetChanged();
            loadNextPage();
        }
    }

    private void setupRecyclerView() {
        adapter = new ProductAdapter(productList);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        rvProducts.setLayoutManager(layoutManager);
        rvProducts.setAdapter(adapter);

        rvProducts.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                
                int visibleItemCount = layoutManager.getChildCount();
                int totalItemCount = layoutManager.getItemCount();
                int firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();

                if (!isLoading && !isLastPage) {
                    if ((visibleItemCount + firstVisibleItemPosition) >= totalItemCount
                            && firstVisibleItemPosition >= 0
                            && totalItemCount >= PAGE_SIZE) {
                        loadNextPage();
                    }
                }
            }
        });
    }

    private void loadNextPage() {
        isLoading = true;
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            int offset = currentPage * PAGE_SIZE;
            List<Product> nextProducts = productDAO.getProductsPaged(PAGE_SIZE, offset);

            runOnUiThread(() -> {
                if (nextProducts.isEmpty()) {
                    isLastPage = true;
                } else {
                    adapter.addProducts(nextProducts);
                    currentPage++;
                }
                isLoading = false;
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (productDAO != null) {
            productDAO.close();
        }
    }
}
