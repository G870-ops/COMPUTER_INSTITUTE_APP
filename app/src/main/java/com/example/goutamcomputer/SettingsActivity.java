package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    @SuppressLint("UseSwitchCompatOrMaterialCode")
    Switch switchDarkMode, switchDaywise, switchTTS;

    Button btnLogout, btnResetData, btnClearEnrollments;
    TextView tvAppVersion;

    SharedPreferences pref;
    SharedPreferences coursePref;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        pref = getSharedPreferences("settings", MODE_PRIVATE);

        // ✅ Load saved Dark Mode
        boolean isDarkMode = pref.getBoolean("darkMode", false);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // 🔗 Bind Views
        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchDaywise = findViewById(R.id.switchDaywise);
        switchTTS = findViewById(R.id.switchTTS);   // ✅ NEW

        btnLogout = findViewById(R.id.btnLogout);
        btnResetData = findViewById(R.id.btnResetData);
        btnClearEnrollments = findViewById(R.id.btnClearEnrollments);
        tvAppVersion = findViewById(R.id.tvAppVersion);

        coursePref = getSharedPreferences("courses", MODE_PRIVATE);

        tvAppVersion.setText("App Version: 1.0");

        // =============================
        // 🌙 Restore Dark Mode State
        // =============================
        switchDarkMode.setChecked(isDarkMode);

        // =============================
        // 📊 Restore Daywise Login Switch
        // =============================
        boolean isEnabled = pref.getBoolean("Login", true);
        switchDaywise.setChecked(isEnabled);

        // =============================
        // 🔊 Restore TTS Switch
        // =============================
        boolean isTtsEnabled = pref.getBoolean("ttsEnabled", true);
        switchTTS.setChecked(isTtsEnabled);

        // =============================
        // 🌙 Dark Mode Toggle
        // =============================
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {

            pref.edit().putBoolean("darkMode", isChecked).apply();

            int mode = isChecked ?
                    AppCompatDelegate.MODE_NIGHT_YES :
                    AppCompatDelegate.MODE_NIGHT_NO;

            AppCompatDelegate.setDefaultNightMode(mode);

            Toast.makeText(this,
                    isChecked ? "Dark Mode Enabled 🌙"
                            : "Light Mode Enabled ☀",
                    Toast.LENGTH_SHORT).show();
        });

        // =============================
        // 📊 Daywise Login Enable/Disable
        // =============================
        switchDaywise.setOnCheckedChangeListener((buttonView, isChecked) -> {

            pref.edit().putBoolean("Login", isChecked).apply();

            Toast.makeText(this,
                    isChecked ? "Login Count Enabled 📊"
                            : "Login Count Disabled ❌",
                    Toast.LENGTH_SHORT).show();
        });

        // =============================
        // 🔊 Text To Speech Enable/Disable
        // =============================
        switchTTS.setOnCheckedChangeListener((buttonView, isChecked) -> {

            pref.edit().putBoolean("ttsEnabled", isChecked).apply();

            Toast.makeText(this,
                    isChecked ? "Voice Greeting Enabled 🔊"
                            : "Voice Greeting Disabled 🔇",
                    Toast.LENGTH_SHORT).show();
        });

        // =============================
        // 🔥 Reset All Data
        // =============================
        btnResetData.setOnClickListener(v -> {
            pref.edit().clear().apply();
            coursePref.edit().clear().apply();

            Toast.makeText(this,
                    "All App Data Reset 🔥",
                    Toast.LENGTH_LONG).show();
        });

        // =============================
        // 📚 Clear Enrollments
        // =============================
        btnClearEnrollments.setOnClickListener(v -> {
            coursePref.edit().clear().apply();

            Toast.makeText(this,
                    "Enrollments Cleared 📚",
                    Toast.LENGTH_LONG).show();
        });

        // =============================
        // 🚪 Logout
        // =============================
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
