package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HelpActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        // Bind views
        TextView tvHelpInfo = findViewById(R.id.tvHelpInfo);
        Button btnContactSupport = findViewById(R.id.btnContactSupport);

        // Set help info (placeholder text)
        tvHelpInfo.setText("Welcome to Goutam Computer Help & Support.\n\n" +
                "FAQ:\n" +
                "1. How to enroll in a course?\n" +
                "2. How to check your fees?\n" +
                "3. How to contact support?\n\n" +
                "For further help, click the button below to contact our support team.");

        // Contact support button
        btnContactSupport.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:support@goutamcomputer.com"));
                intent.putExtra(Intent.EXTRA_SUBJECT, "App Support Request");
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
