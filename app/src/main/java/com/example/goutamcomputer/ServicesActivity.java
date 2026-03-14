package com.example.goutamcomputer;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ServicesActivity extends AppCompatActivity {

    ListView lvServices;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services); // your XML

        lvServices = findViewById(R.id.lvServices);

        // Sample service data
        String[] services = new String[]{
                "Computer Repair - Fast & reliable repairs for desktops and laptops",
                "Software Installation - Windows, Linux, Office, and Antivirus",
                "Networking Solutions - Home & office Wi-Fi setup and troubleshooting",
                "Data Recovery - Recover lost files from HDD, SSD, USB",
                "Hardware Upgrades - RAM, HDD/SSD, Graphics cards installation",
                "Training Courses - Learn computer basics, MS Office, and programming",
                "Virus & Malware Removal - Keep your system safe and clean",
                "Custom PC Builds - Build your own gaming or office PC"
        };

        // Adapter to populate ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_service,   // ✅ use custom layout
                R.id.tvServiceName,      // ✅ TextView id
                services
        );

        lvServices.setAdapter(adapter);


        lvServices.setAdapter(adapter);

        // Click listener for each service
        lvServices.setOnItemClickListener((parent, view, position, id) -> {
            String selectedService = services[position];
            Toast.makeText(ServicesActivity.this, "You selected: " + selectedService, Toast.LENGTH_SHORT).show();
        });
    }
}
