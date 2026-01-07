package com.example.healthscreening.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.Referral;
import com.example.healthscreening.data.ReferralRepository;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReferralAdapter extends RecyclerView.Adapter<ReferralAdapter.VH> {

    public interface OnStatusChangedListener {
        void onStatusChanged();
    }

    private final List<Referral> items;
    private final ReferralRepository repository;
    private final OnStatusChangedListener listener;
    private final SimpleDateFormat df =
            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public ReferralAdapter(List<Referral> items,
                           ReferralRepository repository,
                           OnStatusChangedListener listener) {
        this.items = items;
        this.repository = repository;
        this.listener = listener;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvStudentName, tvStudentId, tvType, tvNotes, tvStatus;
        MaterialButton btnMarkCompleted;
        VH(@NonNull View itemView) {
            super(itemView);
            tvStudentName = itemView.findViewById(R.id.tvStudentName);
            tvStudentId = itemView.findViewById(R.id.tvStudentId);
            tvType = itemView.findViewById(R.id.tvType);
            tvNotes = itemView.findViewById(R.id.tvNotes);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnMarkCompleted = itemView.findViewById(R.id.btnMarkCompleted);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_referral, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Referral r = items.get(position);
        holder.tvStudentName.setText(r.studentName);
        holder.tvStudentId.setText("ID: " + r.studentId);
        holder.tvType.setText("Type: " + r.referralType);
        String dateStr = df.format(new Date(r.createdAt));
        holder.tvNotes.setText(dateStr + " • " + r.notes);
        holder.tvStatus.setText("Status: " + r.status);

        int color;
        if ("Completed".equalsIgnoreCase(r.status)) {
            color = holder.itemView.getResources().getColor(R.color.statusCompleted);
        } else if ("Pending".equalsIgnoreCase(r.status)) {
            color = holder.itemView.getResources().getColor(R.color.statusPending);
        } else {
            color = holder.itemView.getResources().getColor(R.color.textSecondary);
        }
        holder.tvStatus.setTextColor(color);

        if ("Completed".equalsIgnoreCase(r.status)) {
            holder.btnMarkCompleted.setEnabled(false);
            holder.btnMarkCompleted.setAlpha(0.5f);
        } else {
            holder.btnMarkCompleted.setEnabled(true);
            holder.btnMarkCompleted.setAlpha(1f);
        }

        holder.btnMarkCompleted.setOnClickListener(v -> {
            repository.markCompleted(r.id);
            Toast.makeText(v.getContext(), "Marked as completed", Toast.LENGTH_SHORT).show();
            if (listener != null) listener.onStatusChanged();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
