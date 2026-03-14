package com.example.goutamcomputer;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChangeUsernameActivity extends AppCompatActivity {

    EditText etNewUsername, etConfirmUsername;
    Button btnChangeUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_username);

        etNewUsername = findViewById(R.id.etNewUsername);
        etConfirmUsername = findViewById(R.id.etConfirmUsername);
        btnChangeUsername = findViewById(R.id.btnChangeUsername);

        SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);

        btnChangeUsername.setOnClickListener(v -> {

            String newUser = etNewUsername.getText().toString().trim();
            String confirmUser = etConfirmUsername.getText().toString().trim();

            if (newUser.isEmpty() || confirmUser.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newUser.equals(confirmUser)) {
                Toast.makeText(this, "Usernames do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Save new username
            sp.edit().putString("username", newUser).apply();

            Toast.makeText(this, "Username Changed Successfully", Toast.LENGTH_SHORT).show();

            finish(); // Go back
        });
    }
}
