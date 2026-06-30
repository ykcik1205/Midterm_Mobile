package com.phanthingockhuyen.k234111435;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnManageCategories, btnManageProducts, btnStudentInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addViews();
        addEvents();
    }

    private void addViews() {
        btnManageCategories = findViewById(R.id.btnManageCategories);
        btnManageProducts = findViewById(R.id.btnManageProducts);
        btnStudentInfo = findViewById(R.id.btnStudentInfo);
    }

    private void addEvents() {
        if (btnManageCategories != null) {
            btnManageCategories.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                startActivity(intent);
            });
        }

        if (btnManageProducts != null) {
            btnManageProducts.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ProductActivity.class);
                startActivity(intent);
            });
        }

        if (btnStudentInfo != null) {
            btnStudentInfo.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, StudentInformationActivity.class);
                startActivity(intent);
            });
        }
    }
}
