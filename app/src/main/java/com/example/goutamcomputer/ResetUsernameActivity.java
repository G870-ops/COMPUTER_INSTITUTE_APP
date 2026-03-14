package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ResetUsernameActivity extends AppCompatActivity {

    EditText etSecurityAnswer;
    Button btnVerify;

    // 🌈 Rainbow Colors Set (Faster & Better)
    private final Set<String> rainbowColors = new HashSet<>(Arrays.asList(
            "red",
            "orange",
            "yellow",
            "green",
            "blue",
            "indigo",
            "violet"
    ));

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_username);

        etSecurityAnswer = findViewById(R.id.etSecurityAnswer);
        btnVerify = findViewById(R.id.btnVerify);

        SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);
        String savedAnswer = sp.getString("security_answer", "blue");

        btnVerify.setOnClickListener(v -> {

            String answer = etSecurityAnswer.getText()
                    .toString()
                    .trim()
                    .toLowerCase();   // ✅ makes case-insensitive

            if (answer.isEmpty()) {
                Toast.makeText(this,
                        "Please enter security color",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Check if matches saved answer OR any rainbow color
            if (answer.equalsIgnoreCase(savedAnswer) ||
                    rainbowColors.contains(answer)) {

                startActivity(new Intent(this, ChangeUsernameActivity.class));
                finish();

            } else {

                Toast.makeText(this,
                        "Wrong Security Answer ❌\nHint: Rainbow Colors 🌈",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
