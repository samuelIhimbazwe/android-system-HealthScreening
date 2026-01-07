package com.example.healthscreening.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.healthscreening.R;
import com.google.android.material.button.MaterialButton;

public class OnboardingActivity extends AppCompatActivity {

    private static final String PREFS = "onboarding_prefs";
    private static final String KEY_DONE = "onboarding_done";

    private ViewPager2 viewPager;
    private LinearLayout layoutDots;
    private MaterialButton btnNext;
    private int pageCount = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (isOnboardingDone()) {
            openLogin();
            return;
        }

        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        layoutDots = findViewById(R.id.layoutDots);
        btnNext = findViewById(R.id.btnNext);
        MaterialButton btnSkip = findViewById(R.id.btnSkip);

        int[] icons = new int[]{
                android.R.drawable.ic_menu_info_details,
                android.R.drawable.ic_menu_agenda,
                android.R.drawable.ic_menu_edit
        };
        String[] titles = new String[]{
                "Track school screenings",
                "Dashboards & Excel reports",
                "Follow-up & referrals"
        };
        String[] descs = new String[]{
                "Capture student health details quickly, even offline.",
                "See totals, trends, and generate Excel by date range.",
                "Manage follow-up screenings and referrals to care."
        };

        OnboardingAdapter adapter = new OnboardingAdapter(icons, titles, descs);
        viewPager.setAdapter(adapter);
        pageCount = titles.length;

        addDots(0);
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                addDots(position);
                btnNext.setText(position == pageCount - 1 ? "Get Started" : "Next");
            }
        });

        btnSkip.setOnClickListener(v -> finishOnboarding());
        btnNext.setOnClickListener(v -> {
            int pos = viewPager.getCurrentItem();
            if (pos < pageCount - 1) {
                viewPager.setCurrentItem(pos + 1, true);
            } else {
                finishOnboarding();
            }
        });
    }

    private boolean isOnboardingDone() {
        SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
        return sp.getBoolean(KEY_DONE, false);
    }

    private void setOnboardingDone() {
        SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
        sp.edit().putBoolean(KEY_DONE, true).apply();
    }

    private void finishOnboarding() {
        setOnboardingDone();
        openLogin();
    }

    private void openLogin() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void addDots(int current) {
        layoutDots.removeAllViews();
        for (int i = 0; i < pageCount; i++) {
            TextView dot = new TextView(this);
            dot.setText("•");
            dot.setTextSize(24f);
            dot.setPadding(4, 0, 4, 0);
            dot.setAlpha(i == current ? 1f : 0.3f);
            layoutDots.addView(dot);
        }
    }
}
