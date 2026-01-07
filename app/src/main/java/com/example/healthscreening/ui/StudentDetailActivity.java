package com.example.healthscreening.ui;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.ReportExporter;
import com.example.healthscreening.data.Student;
import com.example.healthscreening.data.StudentRepository;
import com.example.healthscreening.data.StudentScreeningRow;
import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class StudentDetailActivity extends AppCompatActivity {

    private TextView tvName, tvMeta;
    private RecyclerView rvHistory;
    private StudentRepository repo;
    private String studentId;
    private final List<StudentScreeningRow> history = new ArrayList<>();
    private ScreeningHistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_detail);

        com.google.android.material.appbar.MaterialToolbar toolbar =
                findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        repo = new StudentRepository(this);

        studentId = getIntent().getStringExtra("student_id");
        if (studentId == null) {
            Toast.makeText(this, "No student ID", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        tvName = findViewById(R.id.tvName);
        tvMeta = findViewById(R.id.tvMeta);
        rvHistory = findViewById(R.id.rvHistory);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ScreeningHistoryAdapter(history);
        rvHistory.setAdapter(adapter);

        MaterialButton btnReport = findViewById(R.id.btnGenerateStudentReport);
        btnReport.setOnClickListener(v -> generateStudentReport());

        loadStudent();
        loadHistory();
    }

    private void loadStudent() {
        Student s = repo.getStudentByStudentId(studentId);
        if (s == null) {
            Toast.makeText(this, "Student not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        tvName.setText(s.name);
        tvMeta.setText("ID: " + s.studentId +
                " • Class: " + s.className +
                " • Gender: " + s.gender);
    }

    private void loadHistory() {
        history.clear();
        history.addAll(repo.getScreeningsForStudent(studentId));
        adapter.notifyDataSetChanged();
    }

    private void generateStudentReport() {
        if (history.isEmpty()) {
            Toast.makeText(this, "No screenings to export", Toast.LENGTH_SHORT).show();
            return;
        }
        long min = Long.MAX_VALUE;
        long max = 0;
        for (StudentScreeningRow r : history) {
            if (r.createdAt < min) min = r.createdAt;
            if (r.createdAt > max) max = r.createdAt;
        }
        try {
            File f = ReportExporter.exportScreeningsToExcel(this, history, min, max);
            Toast.makeText(this, "Student report saved: " + f.getName(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
