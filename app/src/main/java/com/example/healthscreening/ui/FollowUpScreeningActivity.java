package com.example.healthscreening.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.healthscreening.R;
import com.example.healthscreening.data.DatabaseHelper;
import com.example.healthscreening.data.Student;
import com.example.healthscreening.data.StudentRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class FollowUpScreeningActivity extends AppCompatActivity {

    private AutoCompleteTextView actStudent;
    private TextView tvSelectedMeta;
    private TextInputEditText etObs, etHeight, etWeight, etVisionLeft, etVisionRight;
    private CheckBox cbHygieneOk, cbDewormed;

    private StudentRepository studentRepo;
    private DatabaseHelper dbHelper;

    private final List<Student> students = new ArrayList<>();
    private Student selectedStudent = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_followup_screening);

        studentRepo = new StudentRepository(this);
        dbHelper = new DatabaseHelper(this);

        bindViews();
        setupStudentSelector();

        MaterialButton btnSave = findViewById(R.id.btnSave);
        MaterialButton btnReport = findViewById(R.id.btnGenerateReport);

        btnSave.setOnClickListener(v -> saveScreening());
        btnReport.setOnClickListener(v ->
                startActivity(new android.content.Intent(this, ExcelExportActivity.class)));
    }

    private void bindViews() {
        actStudent = findViewById(R.id.actStudent);
        tvSelectedMeta = findViewById(R.id.tvSelectedMeta);
        etObs = findViewById(R.id.etObs);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        etVisionLeft = findViewById(R.id.etVisionLeft);
        etVisionRight = findViewById(R.id.etVisionRight);
        cbHygieneOk = findViewById(R.id.cbHygieneOk);
        cbDewormed = findViewById(R.id.cbDewormed);
    }

    private void setupStudentSelector() {
        students.clear();
        students.addAll(studentRepo.getAllStudents());

        List<String> display = new ArrayList<>();
        for (Student s : students) {
            display.add(s.name + " (" + s.studentId + ")");
        }

        android.widget.ArrayAdapter<String> adapter =
                new android.widget.ArrayAdapter<>(this,
                        android.R.layout.simple_dropdown_item_1line, display);
        actStudent.setAdapter(adapter);

        actStudent.setOnItemClickListener((parent, view, position, id) -> {
            String selectedText = (String) parent.getItemAtPosition(position);
            String sid = extractIdFromDisplay(selectedText);
            selectedStudent = null;
            for (Student s : students) {
                if (s.studentId.equals(sid)) {
                    selectedStudent = s;
                    break;
                }
            }
            if (selectedStudent != null) {
                tvSelectedMeta.setText("ID: " + selectedStudent.studentId +
                        " • Class: " + selectedStudent.className +
                        " • Gender: " + selectedStudent.gender);
            } else {
                tvSelectedMeta.setText("No student selected");
            }
        });
    }

    private String extractIdFromDisplay(String text) {
        int start = text.lastIndexOf('(');
        int end = text.lastIndexOf(')');
        if (start >= 0 && end > start) {
            return text.substring(start + 1, end).trim();
        }
        return text;
    }

    private void saveScreening() {
        if (selectedStudent == null) {
            Toast.makeText(this, "Select a student", Toast.LENGTH_SHORT).show();
            return;
        }

        String visionL = textOf(etVisionLeft);
        String visionR = textOf(etVisionRight);
        String obs = textOf(etObs);

        if (TextUtils.isEmpty(visionL) && TextUtils.isEmpty(visionR) && TextUtils.isEmpty(obs)) {
            Toast.makeText(this,
                    "Enter at least one screening detail (vision or observations)",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("student_id", selectedStudent.studentId);
        values.put("height", parseDouble(textOf(etHeight)));
        values.put("weight", parseDouble(textOf(etWeight)));
        values.put("vision_left", visionL);
        values.put("vision_right", visionR);
        values.put("hygiene_status", cbHygieneOk.isChecked() ? "OK" : "Needs Attention");
        values.put("deworming_status", cbDewormed.isChecked() ? "Done" : "Not Done");
        values.put("observations", obs);
        values.put("created_at", System.currentTimeMillis());
        db.insert(DatabaseHelper.TABLE_SCREENINGS, null, values);

        Toast.makeText(this, "Follow-up screening saved", Toast.LENGTH_SHORT).show();
        clearForm();
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s); } catch (Exception e) { return 0; }
    }

    private String textOf(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }

    private String textOf(EditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }

    private void clearForm() {
        etObs.setText("");
        etHeight.setText("");
        etWeight.setText("");
        etVisionLeft.setText("");
        etVisionRight.setText("");
        cbHygieneOk.setChecked(false);
        cbDewormed.setChecked(false);
    }
}
