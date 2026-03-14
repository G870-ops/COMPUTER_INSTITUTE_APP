package com.example.goutamcomputer;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

@SuppressWarnings("ALL")
public class CoursesActivity extends AppCompatActivity {

    private Button btnBasicComputer, btnMSOffice, btnTally,
            btnDTP, btnJava, btnPython, btnWebDesign;

    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        sp = getSharedPreferences("courses", MODE_PRIVATE);

        btnBasicComputer = findViewById(R.id.btnBasicComputer);
        btnMSOffice = findViewById(R.id.btnMSOffice);
        btnTally = findViewById(R.id.btnTally);
        btnDTP = findViewById(R.id.btnDTP);
        btnJava = findViewById(R.id.btnJava);
        btnPython = findViewById(R.id.btnPython);
        btnWebDesign = findViewById(R.id.btnWebDesign);

        // Course Click Listeners
        btnBasicComputer.setOnClickListener(v ->
                showCourseDialog("Basic Computer",
                        "Duration: 1 Month\nFees: ₹2000\nSyllabus:\n• Computer Basics\n• Typing\n• Internet"));

        btnMSOffice.setOnClickListener(v ->
                showCourseDialog("MS Office",
                        "Duration: 1 Month\nFees: ₹2500\nSyllabus:\n• Word\n• Excel\n• PowerPoint"));

        btnTally.setOnClickListener(v ->
                showCourseDialog("Tally",
                        "Duration: 1 Month\nFees: ₹3000\nSyllabus:\n• Accounting\n• GST"));

        btnDTP.setOnClickListener(v ->
                showCourseDialog("DTP",
                        "Duration: 1 Month\nFees: ₹2500\nSyllabus:\n• Photoshop\n• CorelDraw"));

        btnJava.setOnClickListener(v ->
                showCourseDialog("Java",
                        "Duration: 2 Months\nFees: ₹4000\nSyllabus:\n• OOP\n• GUI\n• File Handling"));

        btnPython.setOnClickListener(v ->
                showCourseDialog("Python",
                        "Duration: 2 Months\nFees: ₹4000\nSyllabus:\n• OOP\n• GUI\n• Data Handling"));

        btnWebDesign.setOnClickListener(v ->
                showCourseDialog("Web Design",
                        "Duration: 1.5 Months\nFees: ₹3500\nSyllabus:\n• HTML\n• CSS\n• JavaScript"));
    }

    // 🔥 FINAL Advanced Course Dialog (Enroll + Cancel)
    private void showCourseDialog(String courseName, String details) {

        boolean alreadyEnrolled = sp.getBoolean(courseName, false);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(courseName);

        if (!alreadyEnrolled) {

            builder.setMessage(details);

            // ✅ ENROLL OPTION
            builder.setPositiveButton("Enroll Now", (dialog, which) -> {

                sp.edit().putBoolean(courseName, true).apply();

                int count = sp.getInt("totalEnrollments", 0);
                sp.edit().putInt("totalEnrollments", count + 1).apply();

                Toast.makeText(this,
                        "Successfully Enrolled in " + courseName + " 🎉",
                        Toast.LENGTH_LONG).show();
            });

        } else {

            builder.setMessage(details + "\n\n✅ You are currently enrolled.");

            // ❌ CANCEL OPTION
            builder.setPositiveButton("Cancel Enrollment", (dialog, which) -> {

                sp.edit().putBoolean(courseName, false).apply();

                int count = sp.getInt("totalEnrollments", 0);
                if (count > 0) {
                    sp.edit().putInt("totalEnrollments", count - 1).apply();
                }

                Toast.makeText(this,
                        "Enrollment Cancelled for " + courseName,
                        Toast.LENGTH_LONG).show();
            });
        }

        builder.setNegativeButton("Close", null);
        builder.show();
    }
}
