package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    TextView tvTitle, tvDescription, tvVersion;
    Button btnContact, btnShare;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        tvTitle = findViewById(R.id.tvTitle);
        tvDescription = findViewById(R.id.tvDescription);
        tvVersion = findViewById(R.id.tvVersion);
        btnContact = findViewById(R.id.btnContact);
        btnShare = findViewById(R.id.btnShare);

        Toast.makeText(this, "Welcome to Goutam Computer 🚀", Toast.LENGTH_SHORT).show();

        // ✨ Fade Animation
        AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
        fadeIn.setDuration(1500);
        tvTitle.startAnimation(fadeIn);

        // 📱 App Version
        tvVersion.setText("Version 1.0");

        // 📞 Contact Button
        btnContact.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:8343957187"));
            startActivity(intent);
        });

        // 📤 Share App Button
        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Download Goutam Computer App Now! 🚀");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        });
    }
}
