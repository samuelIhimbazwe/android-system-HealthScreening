package com.example.healthscreening.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.R;
import com.google.android.material.button.MaterialButton;

public class QRFragment extends Fragment {

    private EditText etStudentId;
    private TextView tvQrResult, tvScanResult;

    public QRFragment() {
        super(R.layout.fragment_qr);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etStudentId = view.findViewById(R.id.etStudentIdQr);
        tvQrResult = view.findViewById(R.id.tvQrCode);
        tvScanResult = view.findViewById(R.id.tvScanResult);

        MaterialButton btnGenerate = view.findViewById(R.id.btnGenerateQr);
        MaterialButton btnScan = view.findViewById(R.id.btnScanQr);

        btnGenerate.setOnClickListener(v -> generateQr());
        btnScan.setOnClickListener(v -> simulateScan());
    }

    private void generateQr() {
        String id = etStudentId.getText() != null
                ? etStudentId.getText().toString().trim() : "";
        if (TextUtils.isEmpty(id)) {
            Toast.makeText(requireContext(), "Enter student ID", Toast.LENGTH_SHORT).show();
            return;
        }
        String qrContent = "STUDENT:" + id;
        tvQrResult.setAlpha(0f);
        tvQrResult.setText("QR DATA: " + qrContent);
        tvQrResult.animate().alpha(1f).setDuration(200).start();
    }

    private void simulateScan() {
        String fakeResult = "STUDENT:12345";
        tvScanResult.setAlpha(0f);
        tvScanResult.setText("Scanned: " + fakeResult + "\n(Open profile in real implementation)");
        tvScanResult.animate().alpha(1f).setDuration(200).start();
    }
}
