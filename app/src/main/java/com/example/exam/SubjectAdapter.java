package com.example.exam;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    private ArrayList<Subject> subjectList;
    private Context context;

    public SubjectAdapter(Context context, ArrayList<Subject> subjectList) {
        this.context = context;
        this.subjectList = subjectList;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        Subject subject = subjectList.get(position);
        holder.tvName.setText(subject.getName());
        holder.tvCode.setText("Code: " + subject.getCode());
        holder.tvTime.setText("Time: " + subject.getExamStart() + " - " + subject.getExamEnd());
        holder.tvDuration.setText("Duration: " + subject.getExamDuration() + " mins");

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, Add_Subject_Activity.class);
            intent.putExtra("isEdit", true);
            intent.putExtra("subjectId", subject.getId());  // IMPORTANT
            intent.putExtra("name", subject.getName());
            intent.putExtra("code", subject.getCode());
            intent.putExtra("start", subject.getExamStart());
            intent.putExtra("end", subject.getExamEnd());
            intent.putExtra("duration", subject.getExamDuration());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return subjectList.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCode, tvTime, tvDuration;
        Button btnEdit;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_subject_name);
            tvCode = itemView.findViewById(R.id.tv_subject_code);
            tvTime = itemView.findViewById(R.id.tv_subject_time);
            tvDuration = itemView.findViewById(R.id.tv_subject_duration);
            btnEdit = itemView.findViewById(R.id.btn_edit); // Make sure this exists in `item_subject.xml`
        }
    }
}