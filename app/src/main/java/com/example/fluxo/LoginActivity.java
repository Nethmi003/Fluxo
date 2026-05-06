package com.example.fluxo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    MaterialButton btnLogin;
    TextView tvSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        SharedPreferences prefs = getSharedPreferences("user", MODE_PRIVATE);

        btnLogin.setOnClickListener(v -> {

            String inputUsername = etUsername.getText().toString().trim();
            String inputPassword = etPassword.getText().toString().trim();

            String savedUsername = prefs.getString("username", null);
            String savedPassword = prefs.getString("password", null);

            if (inputUsername.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (savedUsername == null) {
                Toast.makeText(this, "Please sign up first", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!inputUsername.equals(savedUsername) || !inputPassword.equals(savedPassword)) {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        tvSignUp.setOnClickListener(v ->
                startActivity(new Intent(this, SIgnUpActivity.class))
        );
    }
}