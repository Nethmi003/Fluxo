package com.example.fluxo;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class DeveloperActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;
    MaterialButton btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developer);

        bottomNav = findViewById(R.id.bottomNav);
        btnExit = findViewById(R.id.btnExit);

        btnExit.setOnClickListener(v -> finish());

        // 🔻 Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_dev);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_main) {
                startActivity(new Intent(this, MainActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            if (id == R.id.nav_user) {
                startActivity(new Intent(this, UserInfoActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            // ✅ FIXED: Edit → go to UserInfoActivity (dialog will handle edit)
            if (id == R.id.nav_edit) {
                startActivity(new Intent(this, UserInfoActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            if (id == R.id.nav_dev) {
                return true;
            }

            return false;
        });
    }
}