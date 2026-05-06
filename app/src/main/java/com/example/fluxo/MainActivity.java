package com.example.fluxo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> tasks;
    TaskAdapter adapter;
    ListView listView;
    FloatingActionButton fab;
    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        fab = findViewById(R.id.fab);
        bottomNav = findViewById(R.id.bottomNav);

        // Initialize task list
        tasks = new ArrayList<>();
        tasks.add("Go to town");

        adapter = new TaskAdapter(this, tasks);
        listView.setAdapter(adapter);

        // ➕ ADD TASK
        fab.setOnClickListener(v -> {
            EditText input = new EditText(this);

            new AlertDialog.Builder(this)
                    .setTitle("Add Task")
                    .setView(input)
                    .setPositiveButton("OK", (dialog, which) -> {
                        String task = input.getText().toString().trim();

                        if (!task.isEmpty()) {
                            tasks.add(task);
                            adapter.notifyDataSetChanged();
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // 🔻 Bottom Navigation FIXED
        bottomNav.setSelectedItemId(R.id.nav_main);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_main) {
                return true;
            }

            if (id == R.id.nav_user) {
                startActivity(new Intent(this, UserInfoActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            // ✅ FIXED: Edit → UserInfoActivity (dialog inside)
            if (id == R.id.nav_edit) {
                startActivity(new Intent(this, UserInfoActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            if (id == R.id.nav_dev) {
                startActivity(new Intent(this, DeveloperActivity.class));
                overridePendingTransition(0, 0);
                finish();
                return true;
            }

            return false;
        });
    }
}