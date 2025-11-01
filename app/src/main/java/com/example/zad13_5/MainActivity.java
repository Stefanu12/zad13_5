package com.example.zad13_5;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView welcomeText;
    Button settingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        welcomeText = findViewById(R.id.welcomeText);
        settingsButton = findViewById(R.id.settingsButton);

        SharedPreferences prefs = getSharedPreferences("app_settings", MODE_PRIVATE);
        String name = prefs.getString("user_name", "");

        if (name.isEmpty()) {
            welcomeText.setText("Witaj, gościu!");
        } else {
            welcomeText.setText("Witaj, " + name + " !");
        }

        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("app_settings", MODE_PRIVATE);
        String name = prefs.getString("user_name", "");
        if (name.isEmpty()) {
            welcomeText.setText("Witaj, gościu!");
        } else {
            welcomeText.setText("Witaj, " + name + " !");
        }
    }
}
