package com.example.fluxo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class UserInfoActivity extends AppCompatActivity {

    TextView tvDisplayUsername, tvDisplayEmail;
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_info);

        tvDisplayUsername = findViewById(R.id.tvDisplayUsername);
        tvDisplayEmail = findViewById(R.id.tvDisplayEmail);
        MaterialButton btnEdit = findViewById(R.id.btnEditInfo);
        MaterialButton btnSignOut = findViewById(R.id.btnSignOut);
        bottomNav = findViewById(R.id.bottomNav);

        // ✅ LOAD USER DATA
        SharedPreferences prefs = getSharedPreferences("user", MODE_PRIVATE);
        tvDisplayUsername.setText(prefs.getString("username", "No Username"));
        tvDisplayEmail.setText(prefs.getString("email", "No Email"));

        // 🔻 Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_user);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_main) {
                startActivity(new Intent(this, MainActivity.class));
                overridePendingTransition(0,0);
                finish();
                return true;
            }

            if (id == R.id.nav_user) return true;

            // ✅ FIXED: Open dialog instead of activity
            if (id == R.id.nav_edit) {
                showEditInfoDialog();
                return true;
            }

            if (id == R.id.nav_dev) {
                startActivity(new Intent(this, DeveloperActivity.class));
                overridePendingTransition(0,0);
                finish();
                return true;
            }

            return false;
        });

        // ✅ EDIT BUTTON → OPEN DIALOG
        btnEdit.setOnClickListener(v -> showEditInfoDialog());

        // ✅ SIGN OUT
        btnSignOut.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setMessage("Sign out?")
                    .setPositiveButton("OK", (d,w)->{
                        getSharedPreferences("user",MODE_PRIVATE).edit().clear().apply();
                        startActivity(new Intent(this, LoginActivity.class));
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    // ✅ EDIT DIALOG
    private void showEditInfoDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_edit_info, null);
        builder.setView(view);

        EditText etUsername = view.findViewById(R.id.etEditUsername);
        EditText etEmail = view.findViewById(R.id.etEditEmail);
        MaterialButton btnSave = view.findViewById(R.id.btnSaveEdit);

        SharedPreferences prefs = getSharedPreferences("user", MODE_PRIVATE);

        // Prefill current data
        etUsername.setText(prefs.getString("username", ""));
        etEmail.setText(prefs.getString("email", ""));

        AlertDialog dialog = builder.create();

        btnSave.setOnClickListener(v -> {
            String newUsername = etUsername.getText().toString().trim();
            String newEmail = etEmail.getText().toString().trim();

            if (!newUsername.isEmpty() && !newEmail.isEmpty()) {

                // Save updated data
                prefs.edit()
                        .putString("username", newUsername)
                        .putString("email", newEmail)
                        .apply();

                // Update UI instantly
                tvDisplayUsername.setText(newUsername);
                tvDisplayEmail.setText(newEmail);

                dialog.dismiss();
            }
        });

        dialog.show();
    }
}