package com.example.healthscreening.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Switch;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.healthscreening.R;
import com.google.android.material.button.MaterialButton;

public class SettingsFragment extends Fragment {

    public SettingsFragment() {
        super(R.layout.fragment_settings);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Switch swTheme = view.findViewById(R.id.switchDarkMode);
        MaterialButton btnQr = view.findViewById(R.id.btnOpenQr);
        MaterialButton btnBackup = view.findViewById(R.id.btnOpenBackup);

        final SharedPreferences prefs = requireContext()
                .getSharedPreferences("settings_prefs", Context.MODE_PRIVATE);
        boolean dark = prefs.getBoolean("dark_mode", false);
        swTheme.setChecked(dark);

        swTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("dark_mode", isChecked).apply();
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES
                              : AppCompatDelegate.MODE_NIGHT_NO);
        });

        btnQr.setOnClickListener(v -> openChild(new QRFragment()));
        btnBackup.setOnClickListener(v -> openChild(new BackupRestoreFragment()));
    }

    private void openChild(Fragment f) {
        FragmentTransaction ft = getChildFragmentManager().beginTransaction();
        ft.replace(R.id.settings_child_container, f);
        ft.addToBackStack(null);
        ft.commit();
    }
}
