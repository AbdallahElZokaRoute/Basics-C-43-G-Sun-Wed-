package com.route.basicsc43gsunwed;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {
    Button hotelsButton, calculatorButton, loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        hotelsButton = findViewById(R.id.navigate_to_hotels_button);
        calculatorButton = findViewById(R.id.navigate_to_calculator_button);
        loginButton = findViewById(R.id.navigate_to_login_button);
        hotelsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, HotelsActivity.class);
                startActivity(intent);
            }
        });
        calculatorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("Home","Navigating to calculator Activity");
                startCalculatorActivity();
            }
        });
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

    }

    private void startCalculatorActivity() {
        Intent intent = new Intent(this, CalculatorActivity.class);
        startActivity(intent);
        Log.e("Tag", "startCalculatorActivity: Navigate to Calculator Activity " );
    }
}