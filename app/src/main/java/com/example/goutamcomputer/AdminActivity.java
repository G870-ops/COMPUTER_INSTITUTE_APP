package com.example.goutamcomputer; // Ensure this matches your package name

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminActivity extends AppCompatActivity {

    // Declare buttons matching the IDs in your XML
    private Button btnManageCourses, btnUpdateFees, btnPostNotices, btnManageUsers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ensure the layout file name matches your XML filename (e.g., activity_admin.xml)
        setContentView(R.layout.activity_admin);

        // 1. Initialize the views
        initializeViews();

        // 2. Set up click listeners
        setupClickListeners();
    }

    private void initializeViews() {
        btnManageCourses = findViewById(R.id.btnManageCourses);
        btnUpdateFees = findViewById(R.id.btnUpdateFees);
        btnPostNotices = findViewById(R.id.btnPostNotices);
        btnManageUsers = findViewById(R.id.btnManageUsers);
    }

    private void setupClickListeners() {
        // Manage Courses Button
        btnManageCourses.setOnClickListener(v -> {
            Toast.makeText(AdminActivity.this, "Opening Course Management", Toast.LENGTH_SHORT).show();
            // Logic to open Course Activity goes here
        });

        // Update Fees Button
        btnUpdateFees.setOnClickListener(v -> {
            Toast.makeText(AdminActivity.this, "Opening Fee Settings", Toast.LENGTH_SHORT).show();
            // Logic to open Fees Activity goes here
        });

        // Post Notices Button
        btnPostNotices.setOnClickListener(v -> {
            Toast.makeText(AdminActivity.this, "Redirecting to Notice Board", Toast.LENGTH_SHORT).show();
            // Logic to open Notice Activity goes here
        });

        // Manage Users Button
        btnManageUsers.setOnClickListener(v -> {
            Toast.makeText(AdminActivity.this, "Loading User Database", Toast.LENGTH_SHORT).show();
            // Logic to open User Management Activity goes here
        });
    }
}