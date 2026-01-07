package com.example.healthscreening.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.R;
import com.google.android.material.button.MaterialButton;

public class ScreeningFragment extends Fragment {

    public ScreeningFragment() {
        super(R.layout.fragment_screening);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialButton btnFirst = view.findViewById(R.id.btnFirstScreening);
        MaterialButton btnFollow = view.findViewById(R.id.btnFollowUpScreening);

        btnFirst.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), FirstScreeningActivity.class)));

        btnFollow.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), FollowUpScreeningActivity.class)));
    }
}
