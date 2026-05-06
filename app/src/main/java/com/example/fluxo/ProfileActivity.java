package com.example.fluxo;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);
    }

    private void logout() {
        new AlertDialog.Builder(this)
                .setMessage("Sign out?")
                .setPositiveButton("OK", (d, w) -> {

                    getSharedPreferences("user", MODE_PRIVATE)
                            .edit().clear().apply();

                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}