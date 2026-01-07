package com.example.healthscreening.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.healthscreening.R;
import com.example.healthscreening.data.Student;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.VH> {

    public interface OnStudentClickListener {
        void onStudentClick(Student s);
    }

    private final List<Student> items;
    private final OnStudentClickListener listener;

    public StudentAdapter(List<Student> items, OnStudentClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvMeta;
        VH(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvStudentNameList);
            tvMeta = itemView.findViewById(R.id.tvStudentClassGender);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Student s = items.get(position);
        holder.tvName.setText(s.name);
        holder.tvMeta.setText("Class " + s.className + " • " + s.gender);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onStudentClick(s);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
