package com.example.goutamcomputer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import java.util.concurrent.Executor;

public class LoginActivity extends AppCompatActivity {

    private EditText etUserId, etPassword;
    private Button btnFaceLogin;

    private static final String DEFAULT_USER = "GOUTAM";
    private static final String DEFAULT_PASS = "1234";
    private static final String DEFAULT_SECURITY = "blue";

    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUserId = findViewById(R.id.etUserId);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvForgotPassword = findViewById(R.id.tvForgotPassword);
        TextView tvResetUsername = findViewById(R.id.tvResetUsername);
        btnFaceLogin = findViewById(R.id.btnFaceLogin);

        sp = getSharedPreferences("login", MODE_PRIVATE);

        // ✅ First time setup
        if (!sp.contains("password")) {
            sp.edit()
                    .putString("password", DEFAULT_PASS)
                    .putString("security_answer", DEFAULT_SECURITY)
                    .putString("username", DEFAULT_USER)
                    .apply();
        }

        // 👁 Hide Face button if biometric not available
        checkBiometricAvailability();

        // 🔐 NORMAL LOGIN
        btnLogin.setOnClickListener(v -> {

            String user = etUserId.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            String savedPassword = sp.getString("password", DEFAULT_PASS);
            String savedUsername = sp.getString("username", DEFAULT_USER);

            if (user.equals(savedUsername) && pass.equals(savedPassword)) {

                int count = sp.getInt("loginCount", 0);
                sp.edit().putInt("loginCount", count + 1).apply();
                sp.edit().putBoolean("isLoggedIn", true).apply();

                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                startMain();

            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        });

        tvForgotPassword.setOnClickListener(v ->
                startActivity(new Intent(this, ResetPasswordActivity.class))
        );

        tvResetUsername.setOnClickListener(v ->
                startActivity(new Intent(this, ResetUsernameActivity.class))
        );

        // 🔐 FACE LOGIN (ONLY FOR SAVED USER)
        btnFaceLogin.setOnClickListener(v -> {

            String enteredUser = etUserId.getText().toString().trim();
            String savedUser = sp.getString("username", DEFAULT_USER);

            if (!enteredUser.equals(savedUser)) {
                Toast.makeText(this,
                        "Enter correct username for Face Login",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            animateButton(btnFaceLogin); // 💎 animation
            authenticateUser();
        });
    }

    // ===============================
    // 👁 CHECK BIOMETRIC AVAILABILITY
    // ===============================
    private void checkBiometricAvailability() {

        BiometricManager biometricManager = BiometricManager.from(this);

        if (biometricManager.canAuthenticate(
                BiometricManager.Authenticators.BIOMETRIC_STRONG
                        | BiometricManager.Authenticators.DEVICE_CREDENTIAL)
                != BiometricManager.BIOMETRIC_SUCCESS) {

            btnFaceLogin.setVisibility(View.GONE); // auto hide
        }
    }

    // ===============================
    // 💎 BUTTON ANIMATION
    // ===============================
    private void animateButton(View view) {
        Animation anim = AnimationUtils.loadAnimation(this,
                android.R.anim.fade_in);
        view.startAnimation(anim);
    }

    // ===============================
    // 🔐 FACE AUTH FUNCTION
    // ===============================
    private void authenticateUser() {

        Executor executor = ContextCompat.getMainExecutor(this);

        BiometricPrompt biometricPrompt =
                new BiometricPrompt(this, executor,
                        new BiometricPrompt.AuthenticationCallback() {

                            @Override
                            public void onAuthenticationSucceeded(
                                    @NonNull BiometricPrompt.AuthenticationResult result) {
                                super.onAuthenticationSucceeded(result);

                                int count = sp.getInt("loginCount", 0);
                                sp.edit().putInt("loginCount", count + 1).apply();
                                sp.edit().putBoolean("isLoggedIn", true).apply();

                                Toast.makeText(LoginActivity.this,
                                        "Face Authentication Successful",
                                        Toast.LENGTH_SHORT).show();

                                startMain();
                            }

                            @Override
                            public void onAuthenticationFailed() {
                                super.onAuthenticationFailed();
                                Toast.makeText(LoginActivity.this,
                                        "Authentication Failed",
                                        Toast.LENGTH_SHORT).show();
                            }
                        });

        BiometricPrompt.PromptInfo promptInfo =
                new BiometricPrompt.PromptInfo.Builder()
                        .setTitle("Face Authentication Login")
                        .setSubtitle("Use Face / Fingerprint")
                        .setAllowedAuthenticators(
                                BiometricManager.Authenticators.BIOMETRIC_STRONG
                                        | BiometricManager.Authenticators.DEVICE_CREDENTIAL)
                        .build();

        biometricPrompt.authenticate(promptInfo);
    }

    private void startMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}