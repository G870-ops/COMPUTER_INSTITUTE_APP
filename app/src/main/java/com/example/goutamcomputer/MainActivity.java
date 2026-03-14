package com.example.goutamcomputer;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

@SuppressWarnings("ALL")
public class MainActivity extends AppCompatActivity {

    TextView tvWelcome;
    View mainLayout;
    Button btnCourses, btnServices, btnFees, btnProfile,
            btnNotices, btnContact, btnHelp, btnAbout,
            btnSettings, btnLogout;

    private long backPressedTime;
    private TextToSpeech textToSpeech;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // 🌙 Dark Mode Only (No Follow System)
        SharedPreferences pref = getSharedPreferences("settings", MODE_PRIVATE);
        boolean isDark = pref.getBoolean("darkMode", false);

        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences sp = getSharedPreferences("login", MODE_PRIVATE);

        // 🔐 Login Protection
        if (!sp.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // 🔗 Bind Views
        mainLayout = findViewById(R.id.mainLayout);
        tvWelcome = findViewById(R.id.tvWelcome);

        btnCourses = findViewById(R.id.btnCourses);
        btnServices = findViewById(R.id.btnServices);
        btnFees = findViewById(R.id.btnFees);
        btnProfile = findViewById(R.id.btnProfile);
        btnNotices = findViewById(R.id.btnNotices);
        btnContact = findViewById(R.id.btnContact);
        btnHelp = findViewById(R.id.btnHelp);
        btnAbout = findViewById(R.id.btnAbout);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        String username = sp.getString("username", "User");

        // 🌅 Smart Greeting
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;

        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning ☀️";
            mainLayout.setBackgroundColor(Color.parseColor("#FFF8E1"));
            tvWelcome.setTextColor(Color.parseColor("#FF6F00"));
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon 🌤️";
            mainLayout.setBackgroundColor(Color.parseColor("#E1F5FE"));
            tvWelcome.setTextColor(Color.parseColor("#0277BD"));
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening 🌆";
            mainLayout.setBackgroundColor(Color.parseColor("#EDE7F6"));
            tvWelcome.setTextColor(Color.parseColor("#512DA8"));
        } else {
            greeting = "Good Night 🌙";
            mainLayout.setBackgroundColor(Color.parseColor("#263238"));
            tvWelcome.setTextColor(Color.WHITE);
        }

        String finalGreeting = greeting + ", " + username;
        tvWelcome.setText(finalGreeting);

        // ⭐ Fade Animation
        AlphaAnimation animation = new AlphaAnimation(0.0f, 1.0f);
        animation.setDuration(1500);
        tvWelcome.startAnimation(animation);

        // 🔊 TTS
        boolean isTtsEnabled = pref.getBoolean("ttsEnabled", true);

        if (isTtsEnabled) {

            textToSpeech = new TextToSpeech(this, status -> {
                if (status == TextToSpeech.SUCCESS) {
                    Locale indiaLocale = new Locale("en", "IN");
                    textToSpeech.setLanguage(indiaLocale);
                    textToSpeech.setPitch(0.9f);
                    textToSpeech.setSpeechRate(0.85f);
                    textToSpeech.speak(finalGreeting,
                            TextToSpeech.QUEUE_FLUSH,
                            null,
                            null);
                }
            });

        }

        // =========================
        // 📅 DATE + DAYWISE LOGIN COUNT
        // =========================

        SimpleDateFormat displayFormat =
                new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault());

        String fullDate = displayFormat.format(new Date());

        SimpleDateFormat internalFormat =
                new SimpleDateFormat("yyyyMMdd", Locale.getDefault());

        String todayDate = internalFormat.format(new Date());
        String savedDate = sp.getString("lastLoginDate", "");

        boolean isDaywiseEnabled = pref.getBoolean("daywiseLogin", true);

        int loginCount = sp.getInt("loginCount", 0);

        if (isDaywiseEnabled) {

            if (todayDate.equals(savedDate)) {
                loginCount = loginCount + 1;
            } else {
                loginCount = 1;
            }

            sp.edit()
                    .putInt("loginCount", loginCount)
                    .putString("lastLoginDate", todayDate)
                    .apply();

            tvWelcome.append("\n Date: " + fullDate);
            tvWelcome.append("\n📊 Today Login Count: " + loginCount);

        } else {

            tvWelcome.append("\n Date: " + fullDate);
            tvWelcome.append("\n📊 Daywise Login Count Disabled");

        }

        // 🔘 Button Clicks
        btnCourses.setOnClickListener(v ->
                startActivity(new Intent(this, CoursesActivity.class)));

        btnServices.setOnClickListener(v ->
                startActivity(new Intent(this, ServicesActivity.class)));

        btnFees.setOnClickListener(v ->
                startActivity(new Intent(this, FeesActivity.class)));

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        btnNotices.setOnClickListener(v ->
                startActivity(new Intent(this, NoticesActivity.class)));

        btnContact.setOnClickListener(v ->
                startActivity(new Intent(this, ContactActivity.class)));

        btnHelp.setOnClickListener(v ->
                startActivity(new Intent(this, HelpActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        // 🚪 Logout
        btnLogout.setOnClickListener(v -> {
            sp.edit().putBoolean("isLoggedIn", false).apply();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public void onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            super.onBackPressed();
        } else {
            Toast.makeText(this, "Press again to exit", Toast.LENGTH_SHORT).show();
        }
        backPressedTime = System.currentTimeMillis();
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}
