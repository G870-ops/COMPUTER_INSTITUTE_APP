package com.example.goutamcomputer;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FeesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fees);

        ListView lvFees = findViewById(R.id.lvFees);

        // Sample fee data
        String[] feesData = {
                "Basic Computer\nDuration: 1 Month\nFees: ₹2000\nStatus: Pending",
                "MS Office\nDuration: 1 Month\nFees: ₹2500\nStatus: Paid",
                "Tally\nDuration: 2 Months\nFees: ₹4000\nStatus: Pending",
                "DTP\nDuration: 1 Month\nFees: ₹3000\nStatus: Paid",
                "Java\nDuration: 3 Months\nFees: ₹6000\nStatus: Pending",
                "Python\nDuration: 3 Months\nFees: ₹6000\nStatus: Paid",
                "Web Design\nDuration: 2 Months\nFees: ₹5000\nStatus: Pending"
        };

        // Set adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, feesData);
        lvFees.setAdapter(adapter);

        // Optional: Item click
        lvFees.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(FeesActivity.this, "Selected: " + feesData[position], Toast.LENGTH_SHORT).show()
        );
    }
}
