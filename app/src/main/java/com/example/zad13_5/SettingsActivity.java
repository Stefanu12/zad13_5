package com.example.zad13_5;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    EditText nameInput;
    Switch notifySwitch;
    Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        nameInput = findViewById(R.id.nameInput);
        notifySwitch = findViewById(R.id.notifySwitch);
        saveButton = findViewById(R.id.saveButton);

        SharedPreferences prefs = getSharedPreferences("app_settings", MODE_PRIVATE);

        String savedName = prefs.getString("user_name", "");
        boolean notify = prefs.getBoolean("notifications", false);

        nameInput.setText(savedName);
        notifySwitch.setChecked(notify);


        saveButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString();
            boolean notificationsEnabled = notifySwitch.isChecked();

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("user_name", name);
            editor.putBoolean("notifications", notificationsEnabled);
            editor.apply();

            Toast.makeText(this, "Ustawienia zapisane!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
