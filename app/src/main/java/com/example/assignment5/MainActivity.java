package com.example.assignment5;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.android.material.navigation.NavigationView;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private MaterialToolbar toolbar;
    private SharedPreferences prefs;
    private NavigationView navigationView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(item -> {
            drawerLayout.closeDrawers();

            if (item.getItemId() == R.id.nav_dashboard) {
                startActivity(new android.content.Intent(MainActivity.this, DashboardActivity.class));
                return true;
            } else if (item.getItemId() == R.id.nav_settings) {
                Toast.makeText(MainActivity.this, "Settings clicked", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });

        setSupportActionBar(toolbar);

        // Remove default app title (Assignment5)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        toolbar.setTitle("Welcome Screen");

        prefs = getSharedPreferences("student_prefs", MODE_PRIVATE);

        Button btnAddInfo = findViewById(R.id.btnAddInfo);
        Button btnViewInfo = findViewById(R.id.btnViewInfo);

        btnAddInfo.setOnClickListener(v -> openAddStudentDialog());

        btnViewInfo.setOnClickListener(v -> {
            Toast.makeText(this, "View Info screen will be added next", Toast.LENGTH_SHORT).show();
        });

    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem item = menu.add("Menu");
        item.setIcon(R.drawable.ic_menu);
        item.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        drawerLayout.openDrawer(GravityCompat.START);
        return true;
    }

    private void openAddStudentDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_student, null);

        EditText etName = view.findViewById(R.id.etName);
        EditText etProgram = view.findViewById(R.id.etProgram);
        EditText etEmail = view.findViewById(R.id.etEmail);
        EditText etCode = view.findViewById(R.id.etCode);
        EditText etSemester = view.findViewById(R.id.etSemester);

        // Optional: pre-fill if already saved
        etName.setText(prefs.getString("name", ""));
        etProgram.setText(prefs.getString("program", ""));
        etEmail.setText(prefs.getString("email", ""));
        etCode.setText(prefs.getString("code", ""));
        etSemester.setText(prefs.getString("semester", ""));

        new AlertDialog.Builder(this)
                .setTitle("Add Student Info")
                .setView(view)
                .setPositiveButton("Save Info", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String program = etProgram.getText().toString().trim();
                    String email = etEmail.getText().toString().trim();
                    String code = etCode.getText().toString().trim();
                    String semester = etSemester.getText().toString().trim();

                    // Simple validation
                    if (name.isEmpty() || program.isEmpty() || email.isEmpty()) {
                        Toast.makeText(this, "Please fill Name, Program and Email.", Toast.LENGTH_LONG).show();
                        return;
                    }

                    prefs.edit()
                            .putString("name", name)
                            .putString("program", program)
                            .putString("email", email)
                            .putString("code", code)
                            .putString("semester", semester)
                            .apply();

                    Toast.makeText(this, "Student Info Saved ✅", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
