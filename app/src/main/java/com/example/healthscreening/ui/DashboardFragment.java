package com.example.healthscreening.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthscreening.R;
import com.example.healthscreening.data.ReferralRepository;
import com.example.healthscreening.data.StudentRepository;
import com.google.android.material.button.MaterialButton;

import java.util.Calendar;

public class DashboardFragment extends Fragment {

    private StudentRepository studentRepo;
    private ReferralRepository referralRepo;

    private TextView tvTotalStudents, tvTotalScreenings, tvThisWeek, tvWeeklyProgress;
    private ProgressBar progressWeek;
    private TextView tvRefTotal, tvRefPending, tvRefCompleted;
    private TextView tvTrendBars;

    public DashboardFragment() {
        super(R.layout.fragment_dashboard);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        studentRepo = new StudentRepository(requireContext());
        referralRepo = new ReferralRepository(requireContext());

        tvTotalStudents = view.findViewById(R.id.tvTotalStudents);
        tvTotalScreenings = view.findViewById(R.id.tvTotalScreenings);
        tvThisWeek = view.findViewById(R.id.tvThisWeek);
        tvWeeklyProgress = view.findViewById(R.id.tvWeeklyProgress);
        progressWeek = view.findViewById(R.id.progressWeek);

        tvRefTotal = view.findViewById(R.id.tvRefTotal);
        tvRefPending = view.findViewById(R.id.tvRefPending);
        tvRefCompleted = view.findViewById(R.id.tvRefCompleted);

        tvTrendBars = view.findViewById(R.id.tvTrendBars);

        MaterialButton btnReport = view.findViewById(R.id.btnGenerateReport);
        btnReport.setOnClickListener(v ->
                startActivity(new Intent(requireContext(), ExcelExportActivity.class)));

        View summaryInner = view.findViewById(R.id.summaryInner);
        summaryInner.setAlpha(0f);
        summaryInner.setScaleX(0.9f);
        summaryInner.setScaleY(0.9f);
        summaryInner.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(300)
                .start();
    }

    @Override
    public void onResume() {
        super.onResume();
        updateDashboard();
    }

    private void updateDashboard() {
        int totalStudents = studentRepo.getTotalStudents();
        int totalScreenings = studentRepo.getTotalScreenings();

        tvTotalStudents.setText("Total students: " + totalStudents);
        tvTotalScreenings.setText("Total screenings: " + totalScreenings);

        int weeklyTarget = 50;

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
        long weekEnd = cal.getTimeInMillis();

        cal.add(Calendar.DAY_OF_MONTH, -6);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        long weekStart = cal.getTimeInMillis();

        int thisWeekCount = studentRepo.getScreeningCountBetween(weekStart, weekEnd);
        tvThisWeek.setText("This week: " + thisWeekCount + " screenings");

        int pct = weeklyTarget > 0
                ? Math.min(100, (int) ((thisWeekCount * 100f) / weeklyTarget))
                : 0;
        progressWeek.setProgress(pct);
        tvWeeklyProgress.setText("Weekly target: " + pct + "% of " + weeklyTarget);

        int totalRef = referralRepo.getTotalReferrals();
        int pendingRef = referralRepo.getReferralCountByStatus("Pending");
        int completedRef = referralRepo.getReferralCountByStatus("Completed");

        tvRefTotal.setText("Total: " + totalRef);
        tvRefPending.setText("Pending: " + pendingRef);
        tvRefCompleted.setText("Completed: " + completedRef);

        int[] last7 = studentRepo.getScreeningsPerDayLastNDays(7);
        tvTrendBars.setText(buildTrendBars(last7));
    }

    private String buildTrendBars(int[] counts) {
        if (counts == null || counts.length == 0) return "_";
        int max = 0;
        for (int c : counts) if (c > max) max = c;
        if (max == 0) {
            StringBuilder sb = new StringBuilder();
            for (int ignored : counts) sb.append("_");
            return sb.toString();
        }
        char[] levels = new char[]{'_', '▂', '▃', '▄', '▅', '▆', '▇'};
        StringBuilder out = new StringBuilder();
        for (int c : counts) {
            int idx = (int) Math.round((c * (levels.length - 1)) / (double) max);
            if (idx < 0) idx = 0;
            if (idx >= levels.length) idx = levels.length - 1;
            out.append(levels[idx]);
        }
        return out.toString();
    }
}
