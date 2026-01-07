package com.example.healthscreening.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.DatePicker;

import androidx.appcompat.app.AppCompatActivity;

import com.example.healthscreening.R;
import com.example.healthscreening.data.ReportExporter;
import com.example.healthscreening.data.StudentRepository;
import com.example.healthscreening.data.StudentScreeningRow;
import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.util.Calendar;
import java.util.List;

public class ExcelExportActivity extends AppCompatActivity {

    private EditText etStartDate, etEndDate, etClassFilter, etGenderFilter;
    private long startMillis = -1;
    private long endMillis = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excel_export);

        com.google.android.material.appbar.MaterialToolbar toolbar =
                findViewById(R.id.toolbarExport);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        etStartDate = findViewById(R.id.etStartDate);
        etEndDate = findViewById(R.id.etEndDate);
        etClassFilter = findViewById(R.id.etClassFilter);
        etGenderFilter = findViewById(R.id.etGenderFilter);

        MaterialButton btnGenerate = findViewById(R.id.btnGenerateReportExcel);

        etStartDate.setOnClickListener(v -> pickDate(true));
        etEndDate.setOnClickListener(v -> pickDate(false));
        btnGenerate.setOnClickListener(v -> generateReport());
    }

    private void pickDate(boolean isStart) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (DatePicker view, int year, int month, int dayOfMonth) -> {
            cal.set(year, month, dayOfMonth, 0, 0, 0);
            long millis = cal.getTimeInMillis();
            String text = year + "-" + (month + 1) + "-" + dayOfMonth;
            if (isStart) {
                startMillis = millis;
                etStartDate.setText(text);
            } else {
                cal.set(year, month, dayOfMonth, 23, 59, 59);
                endMillis = cal.getTimeInMillis();
                etEndDate.setText(text);
            }
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void generateReport() {
        if (startMillis <= 0 || endMillis <= 0) {
            Toast.makeText(this, "Select start and end dates", Toast.LENGTH_SHORT).show();
            return;
        }

        String classFilter = textOf(etClassFilter);
        String genderFilter = textOf(etGenderFilter);

        StudentRepository repo = new StudentRepository(this);
        List<StudentScreeningRow> rows = repo.getScreeningsForPeriod(
                startMillis, endMillis,
                classFilter.isEmpty() ? null : classFilter,
                genderFilter.isEmpty() ? null : genderFilter);

        if (rows.isEmpty()) {
            Toast.makeText(this, "No data for selected filters", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            File file = ReportExporter.exportScreeningsToExcel(this, rows, startMillis, endMillis);
            Toast.makeText(this, "Report created: " + file.getName(), Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Error creating report: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private String textOf(EditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
