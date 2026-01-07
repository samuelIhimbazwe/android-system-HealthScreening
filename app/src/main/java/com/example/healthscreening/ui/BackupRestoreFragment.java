package com.example.healthscreening.ui;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.R;
import com.google.android.material.button.MaterialButton;

public class BackupRestoreFragment extends Fragment {

    private ProgressBar progress;

    public BackupRestoreFragment() {
        super(R.layout.fragment_backup_restore);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        progress = view.findViewById(R.id.progressBackup);
        MaterialButton btnBackup = view.findViewById(R.id.btnBackup);
        MaterialButton btnRestore = view.findViewById(R.id.btnRestore);

        btnBackup.setOnClickListener(v -> simulateTask("Backup completed"));
        btnRestore.setOnClickListener(v -> simulateTask("Restore completed"));
    }

    private void simulateTask(String message) {
        progress.setScaleX(0.8f);
        progress.setScaleY(0.8f);
        progress.setAlpha(0f);
        progress.setVisibility(View.VISIBLE);
        progress.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(150)
                .start();

        new Handler().postDelayed(() -> {
            progress.animate()
                    .alpha(0f)
                    .setDuration(150)
                    .withEndAction(() -> progress.setVisibility(View.GONE))
                    .start();
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
        }, 1500);
    }
}
