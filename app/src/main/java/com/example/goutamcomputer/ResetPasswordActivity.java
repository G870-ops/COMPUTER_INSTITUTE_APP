package com.example.goutamcomputer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.List;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etSecurityAnswer;
    Button btnVerify;

    // 🌈 Rainbow Colors List
    List<String> rainbowColors = Arrays.asList(
            "red",
            "orange",
            "yellow",
            "green",
            "blue",
            "indigo",
            "violet"
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etSecurityAnswer = findViewById(R.id.etSecurityAnswer);
        btnVerify = findViewById(R.id.btnVerify);

        btnVerify.setOnClickListener(v -> {

            String answer = etSecurityAnswer.getText().toString().trim().toLowerCase();

            if (rainbowColors.contains(answer)) {

                startActivity(new Intent(this, ChangePasswordActivity.class));
                finish();

            } else {

                Toast.makeText(this,
                        "Wrong Security Answer ❌\nHint: Rainbow Colors 🌈",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
