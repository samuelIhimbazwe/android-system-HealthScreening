package com.example.healthscreening.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.StudentScreeningRow;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ScreeningHistoryAdapter extends RecyclerView.Adapter<ScreeningHistoryAdapter.VH> {

    private final List<StudentScreeningRow> items;
    private final SimpleDateFormat df =
            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public ScreeningHistoryAdapter(List<StudentScreeningRow> items) {
        this.items = items;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvDate, tvVision, tvHygiene, tvObs;
        VH(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvVision = itemView.findViewById(R.id.tvVision);
            tvHygiene = itemView.findViewById(R.id.tvHygiene);
            tvObs = itemView.findViewById(R.id.tvObs);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_screening_history, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        StudentScreeningRow r = items.get(position);
        holder.tvDate.setText(df.format(new Date(r.createdAt)));
        holder.tvVision.setText("Vision L/R: " + r.visionLeft + " / " + r.visionRight);
        holder.tvHygiene.setText("Hygiene: " + r.hygieneStatus + " • Deworming: " + r.dewormingStatus);
        holder.tvObs.setText("Notes: " + r.observations);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
