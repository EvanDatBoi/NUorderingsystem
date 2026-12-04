package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        TextView WelcomeText = findViewById(R.id.WelcomeText);
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        WelcomeText.setText("Welcome, " + username + "!");

        Button ViewOrdButton = findViewById(R.id.ViewOrdButton);
        ViewOrdButton.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ViewOrderActivity.class);
            startActivity(intent);
        });

    }
}