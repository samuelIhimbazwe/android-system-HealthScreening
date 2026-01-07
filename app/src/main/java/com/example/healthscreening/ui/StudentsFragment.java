package com.example.healthscreening.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.Student;
import com.example.healthscreening.data.StudentRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class StudentsFragment extends Fragment {

    private StudentRepository repo;
    private RecyclerView rv;
    private StudentAdapter adapter;
    private final List<Student> allStudents = new ArrayList<>();
    private final List<Student> filtered = new ArrayList<>();
    private TextInputEditText etSearch;
    private TextView tvEmpty;

    public StudentsFragment() {
        super(R.layout.fragment_students);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repo = new StudentRepository(requireContext());

        etSearch = view.findViewById(R.id.etSearch);
        rv = view.findViewById(R.id.rvStudents);
        tvEmpty = view.findViewById(R.id.tvEmptyStudents);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new StudentAdapter(filtered, s -> openDetail(s.studentId));
        rv.setAdapter(adapter);

        MaterialButton btnAdd = view.findViewById(R.id.btnAddStudent);
        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), FirstScreeningActivity.class)));

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilter(s.toString());
            }
            @Override public void afterTextChanged(Editable s) { }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        loadStudents();
    }

    private void loadStudents() {
        allStudents.clear();
        allStudents.addAll(repo.getAllStudents());
        String query = etSearch.getText() != null ? etSearch.getText().toString() : "";
        applyFilter(query);
    }

    private void applyFilter(String query) {
        String q = query.trim().toLowerCase();
        filtered.clear();
        if (q.isEmpty()) {
            filtered.addAll(allStudents);
        } else {
            for (Student s : allStudents) {
                if (s.name.toLowerCase().contains(q)
                        || s.className.toLowerCase().contains(q)
                        || s.gender.toLowerCase().contains(q)
                        || s.studentId.toLowerCase().contains(q)) {
                    filtered.add(s);
                }
            }
        }
        adapter.notifyDataSetChanged();
        if (tvEmpty != null) {
            tvEmpty.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
        }
    }

    private void openDetail(String studentId) {
        Intent i = new Intent(requireContext(), StudentDetailActivity.class);
        i.putExtra("student_id", studentId);
        startActivity(i);
    }
}
