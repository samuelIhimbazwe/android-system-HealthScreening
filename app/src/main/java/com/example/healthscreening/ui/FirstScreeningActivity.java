package com.example.healthscreening.ui;

import android.content.ContentValues;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.healthscreening.R;
import com.example.healthscreening.data.DatabaseHelper;
import com.example.healthscreening.data.StudentRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import android.database.sqlite.SQLiteDatabase;

public class FirstScreeningActivity extends AppCompatActivity {

    private TextInputEditText etName, etStudentId, etObs, etHeight, etWeight, etVisionLeft, etVisionRight;
    private AutoCompleteTextView actClass, actGender;
    private CheckBox cbHygieneOk, cbDewormed;
    private TextInputLayout tilName, tilStudentId, tilClass, tilGender;
    private MaterialButton btnSave, btnAddAnother, btnReport;

    private StudentRepository studentRepo;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_screening);

        studentRepo = new StudentRepository(this);
        dbHelper = new DatabaseHelper(this);

        bindViews();

        btnSave.setOnClickListener(v -> {
            animateButton(btnSave);
            saveStudent(false);
        });
        btnAddAnother.setOnClickListener(v -> {
            animateButton(btnAddAnother);
            saveStudent(true);
        });
        btnReport.setOnClickListener(v -> {
            animateButton(btnReport);
            startActivity(new android.content.Intent(this, ExcelExportActivity.class));
        });
    }

    private void bindViews() {
        tilName = findViewById(R.id.tilName);
        tilStudentId = findViewById(R.id.tilStudentId);
        tilClass = findViewById(R.id.tilClass);
        tilGender = findViewById(R.id.tilGender);

        etName = findViewById(R.id.etName);
        etStudentId = findViewById(R.id.etStudentId);
        etObs = findViewById(R.id.etObs);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);
        etVisionLeft = findViewById(R.id.etVisionLeft);
        etVisionRight = findViewById(R.id.etVisionRight);
        cbHygieneOk = findViewById(R.id.cbHygieneOk);
        cbDewormed = findViewById(R.id.cbDewormed);

        actClass = findViewById(R.id.actClass);
        actGender = findViewById(R.id.actGender);

        btnSave = findViewById(R.id.btnSave);
        btnAddAnother = findViewById(R.id.btnAddAnother);
        btnReport = findViewById(R.id.btnGenerateReport);

        String[] classes = new String[]{"Class 1", "Class 2", "Class 3", "Class 4", "Class 5", "Class 6", "Class 7", "Class 8"};
        android.widget.ArrayAdapter<String> classAdapter = new android.widget.ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, classes);
        actClass.setAdapter(classAdapter);

        String[] genders = new String[]{"Male", "Female", "Other"};
        android.widget.ArrayAdapter<String> genderAdapter = new android.widget.ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, genders);
        actGender.setAdapter(genderAdapter);

        actClass.setOnClickListener(v -> actClass.showDropDown());
        actGender.setOnClickListener(v -> actGender.showDropDown());
    }

    private void clearErrors() {
        tilName.setError(null);
        tilStudentId.setError(null);
        tilClass.setError(null);
        tilGender.setError(null);
    }

    private void saveStudent(boolean clearForNext) {
        clearErrors();

        String name = textOf(etName);
        String studentId = textOf(etStudentId);
        String className = actClass.getText() != null ? actClass.getText().toString().trim() : "";
        String gender = actGender.getText() != null ? actGender.getText().toString().trim() : "";

        boolean ok = true;
        if (name.isEmpty()) { tilName.setError("Required"); ok = false; }
        if (studentId.isEmpty()) { tilStudentId.setError("Required"); ok = false; }
        if (className.isEmpty()) { tilClass.setError("Select a class"); ok = false; }
        if (gender.isEmpty()) { tilGender.setError("Select gender"); ok = false; }
        if (!ok) {
            Toast.makeText(this, "Fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean inserted = studentRepo.insertStudentIfNotExists(studentId, name, className, gender);
        if (!inserted) {
            tilStudentId.setError("Student ID already exists");
            Toast.makeText(this, "Student with this ID already exists", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("student_id", studentId);
        values.put("height", parseDouble(textOf(etHeight)));
        values.put("weight", parseDouble(textOf(etWeight)));
        values.put("vision_left", textOf(etVisionLeft));
        values.put("vision_right", textOf(etVisionRight));
        values.put("hygiene_status", cbHygieneOk.isChecked() ? "OK" : "Needs Attention");
        values.put("deworming_status", cbDewormed.isChecked() ? "Done" : "Not Done");
        values.put("observations", textOf(etObs));
        values.put("created_at", System.currentTimeMillis());
        db.insert(DatabaseHelper.TABLE_SCREENINGS, null, values);

        Toast.makeText(this, "Student saved", Toast.LENGTH_SHORT).show();
        if (clearForNext) clearForm();
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s); } catch (Exception e) { return 0; }
    }

    private String textOf(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }

    private void clearForm() {
        etName.setText("");
        etStudentId.setText("");
        etObs.setText("");
        etHeight.setText("");
        etWeight.setText("");
        etVisionLeft.setText("");
        etVisionRight.setText("");
        cbHygieneOk.setChecked(false);
        cbDewormed.setChecked(false);
        actClass.setText("", false);
        actGender.setText("", false);
    }

    private void animateButton(MaterialButton btn) {
        ViewPropertyAnimator anim = btn.animate();
        anim.scaleX(0.96f).scaleY(0.96f).setDuration(80)
                .withEndAction(() -> btn.animate()
                        .scaleX(1f).scaleY(1f).setDuration(80))
                .start();
    }
}
