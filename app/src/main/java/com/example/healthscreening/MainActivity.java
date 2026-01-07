package com.example.healthscreening;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.ui.DashboardFragment;
import com.example.healthscreening.ui.ReferralsFragment;
import com.example.healthscreening.ui.ScreeningFragment;
import com.example.healthscreening.ui.SettingsFragment;
import com.example.healthscreening.ui.StudentsFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Apply saved dark mode preference before setting content view
        SharedPreferences prefs = getSharedPreferences("settings_prefs", MODE_PRIVATE);
        boolean dark = prefs.getBoolean("dark_mode", false);
        AppCompatDelegate.setDefaultNightMode(
                dark ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            String title;
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                selected = new DashboardFragment();
                title = "Dashboard";
            } else if (id == R.id.nav_students) {
                selected = new StudentsFragment();
                title = "Students";
            } else if (id == R.id.nav_screening) {
                selected = new ScreeningFragment();
                title = "Screening";
            } else if (id == R.id.nav_referrals) {
                selected = new ReferralsFragment();
                title = "Referrals";
            } else {
                selected = new SettingsFragment();
                title = "Settings";
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container_main, selected)
                    .commit();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(title);
            }
            return true;
        });

        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_dashboard);
        }
    }
}
