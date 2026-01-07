package com.example.healthscreening.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.Referral;
import com.example.healthscreening.data.ReferralRepository;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class ReferralsFragment extends Fragment {

    private ReferralRepository repository;
    private RecyclerView rv;
    private ReferralAdapter adapter;
    private final List<Referral> data = new ArrayList<>();
    private String currentFilter = "All";

    private Button btnAll, btnPending, btnCompleted;
    private EditText etStudentId, etStudentName, etType, etNotes;
    private TextView tvEmpty;

    public ReferralsFragment() {
        super(R.layout.fragment_referrals);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        repository = new ReferralRepository(requireContext());

        btnAll = view.findViewById(R.id.btnFilterAll);
        btnPending = view.findViewById(R.id.btnFilterPending);
        btnCompleted = view.findViewById(R.id.btnFilterCompleted);

        etStudentId = view.findViewById(R.id.etStudentIdRef);
        etStudentName = view.findViewById(R.id.etStudentNameRef);
        etType = view.findViewById(R.id.etReferralType);
        etNotes = view.findViewById(R.id.etReferralNotes);

        MaterialButton btnCreate = view.findViewById(R.id.btnCreateReferral);

        rv = view.findViewById(R.id.rvReferrals);
        tvEmpty = view.findViewById(R.id.tvEmptyReferrals);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new ReferralAdapter(data, repository, this::reloadData);
        rv.setAdapter(adapter);

        btnCreate.setOnClickListener(v -> createReferral());

        btnAll.setOnClickListener(v -> {
            currentFilter = "All";
            updateFilterButtons();
            reloadData();
        });
        btnPending.setOnClickListener(v -> {
            currentFilter = "Pending";
            updateFilterButtons();
            reloadData();
        });
        btnCompleted.setOnClickListener(v -> {
            currentFilter = "Completed";
            updateFilterButtons();
            reloadData();
        });

        updateFilterButtons();
        reloadData();
    }

    private void createReferral() {
        String sid = textOf(etStudentId);
        String name = textOf(etStudentName);
        String type = textOf(etType);
        String notes = textOf(etNotes);

        if (TextUtils.isEmpty(sid) || TextUtils.isEmpty(name) || TextUtils.isEmpty(type)) {
            Toast.makeText(requireContext(), "Student ID, name and type are required", Toast.LENGTH_SHORT).show();
            return;
        }

        repository.insertReferral(sid, name, type, notes);
        Toast.makeText(requireContext(), "Referral created", Toast.LENGTH_SHORT).show();
        etType.setText("");
        etNotes.setText("");

        currentFilter = "Pending";
        updateFilterButtons();
        reloadData();
    }

    private void reloadData() {
        data.clear();
        data.addAll(repository.getReferrals(currentFilter));
        adapter.notifyDataSetChanged();
        if (tvEmpty != null) {
            tvEmpty.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }

    private void updateFilterButtons() {
        setSelected(btnAll, "All".equals(currentFilter));
        setSelected(btnPending, "Pending".equals(currentFilter));
        setSelected(btnCompleted, "Completed".equals(currentFilter));
    }

    private void setSelected(Button b, boolean selected) {
        b.setAlpha(selected ? 1f : 0.5f);
    }

    private String textOf(EditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
