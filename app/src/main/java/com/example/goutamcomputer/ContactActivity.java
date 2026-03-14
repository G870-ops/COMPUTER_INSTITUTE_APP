package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    private TextView tvPhone;
    private TextView tvEmail;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        // Bind views
        TextView tvAddress = findViewById(R.id.tvAddress);
        tvPhone = findViewById(R.id.tvPhone);
        tvEmail = findViewById(R.id.tvEmail);

        Button btnCall = findViewById(R.id.btnCall);
        Button btnWhatsApp = findViewById(R.id.btnWhatsApp);
        Button btnEmail = findViewById(R.id.btnEmail);

        // Set contact details
        tvAddress.setText("SANCTORIA BAZAAR, KULTI , WEST BENGAL");
        tvPhone.setText("+91 8343957187");
        tvEmail.setText("goutamgupta637@gmail.com");

        // Call button
        btnCall.setOnClickListener(v -> {
            String phone = tvPhone.getText().toString();
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone));
            startActivity(intent);
        });

        // WhatsApp button
        btnWhatsApp.setOnClickListener(v -> {
            String phoneWithCountryCode = "+918343957187"; // WhatsApp number with country code
            String message = "Hello, I want to contact Goutam Computer.";
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://api.whatsapp.com/send?phone=" + phoneWithCountryCode + "&text=" + Uri.encode(message)));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
            }
        });

        // Email button
        btnEmail.setOnClickListener(v -> {
            String email = tvEmail.getText().toString();
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Inquiry");
            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}
