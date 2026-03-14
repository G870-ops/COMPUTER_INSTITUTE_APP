package com.example.goutamcomputer;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class NoticesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notices);

        // Bind RecyclerView
        RecyclerView rvNotices = findViewById(R.id.rvNotices);
        rvNotices.setLayoutManager(new LinearLayoutManager(this));

        // Sample notices (replace with DB / API later)
        List<String> noticeList = new ArrayList<>();
        noticeList.add("New batch starting from 10th Feb");
        noticeList.add("Holiday on 26th Jan");
        noticeList.add("Exam schedule released for MS Office course");
        noticeList.add("Fee reminder: Payment due by 15th Feb");
        noticeList.add("COVID-19 safety guidelines updated");

        // Set adapter
        NoticesAdapter adapter = new NoticesAdapter(noticeList);
        rvNotices.setAdapter(adapter);
    }
}
