package com.example.healthscreening.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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
