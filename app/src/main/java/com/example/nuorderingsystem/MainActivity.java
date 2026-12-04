package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView NUlogo;
    TextView NUordtext;
    TextView Welcometext;
    EditText UsernameInput;
    EditText PasswordInput;
    Button LoginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        NUlogo = findViewById(R.id.NUlogo);
        NUordtext = findViewById(R.id.NUordtext);
        Welcometext = findViewById(R.id.Welcometext);
        UsernameInput = findViewById(R.id.UsernameInput);
        PasswordInput = findViewById(R.id.PasswordInput);
        LoginButton = findViewById(R.id.LoginButton);

        LoginButton.setOnClickListener(v -> {
            String username = UsernameInput.getText().toString().trim();
            String password = PasswordInput.getText().toString();

            if (username.equals("student") && password.equals("12345")) {
                Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                intent.putExtra("username", username);
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Invalid username or password!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}