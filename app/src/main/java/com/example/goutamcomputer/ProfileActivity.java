package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageView ivProfilePic;
    TextView tvName, tvCourse, tvJoinDate, tvProgress, tvCertificateStatus;
    TextView tvEmail, tvPhone, tvAddress, tvFeesStatus, tvRemarks;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile); // Your XML

        // Bind views
        ivProfilePic = findViewById(R.id.ivProfilePic);
        tvName = findViewById(R.id.tvName);
        tvCourse = findViewById(R.id.tvCourse);
        tvJoinDate = findViewById(R.id.tvJoinDate);
        tvProgress = findViewById(R.id.tvProgress);
        tvCertificateStatus = findViewById(R.id.tvCertificateStatus);
        tvEmail = findViewById(R.id.tvEmail);
        tvPhone = findViewById(R.id.tvPhone);
        tvAddress = findViewById(R.id.tvAddress);
        tvFeesStatus = findViewById(R.id.tvFeesStatus);
        tvRemarks = findViewById(R.id.tvRemarks);

        // Load username from SharedPreferences
        SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);
        String username = sp.getString("username", "Goutam Gupta");

        // Set dynamic profile info
        tvName.setText("Name: " + username);
        tvCourse.setText("Course Enrolled: Computer Programing");
        tvJoinDate.setText("Join Date: 01-Jan-2026");
        tvProgress.setText("Course Progress: 60%");
        tvCertificateStatus.setText("Certificate Status: Pending");
        tvEmail.setText("Email: " + username.toLowerCase() + "goutamgupta637@gmail.com");
        tvPhone.setText("Phone: +91 8343957187");
        tvAddress.setText("Address: sanctoria Bazaar, GT Road, kulti");
        tvFeesStatus.setText("Fees Status: Paid");
        tvRemarks.setText("Remarks: Excellent progress!");

        // Optional: set profile picture (demo uses default launcher)
       // ivProfilePic.setImageResource(R.mipmap.ic_launcher_round); //
    }
}
