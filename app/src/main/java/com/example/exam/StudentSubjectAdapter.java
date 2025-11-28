package com.example.exam;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentSubjectAdapter extends RecyclerView.Adapter<StudentSubjectAdapter.ViewHolder> {

    Context context;
    ArrayList<TotalSub> list;

    public StudentSubjectAdapter(Context context, ArrayList<TotalSub> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public StudentSubjectAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student_subject, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentSubjectAdapter.ViewHolder holder, int position) {
        TotalSub sub = list.get(position);
        holder.name.setText("Name: " + sub.getName());
        holder.code.setText("Code: " + sub.getCode());
        holder.test.setText("Test: " + sub.getTest());
        holder.examStart.setText("Start: " + sub.getExamStart());
        holder.examEnd.setText("End: " + sub.getExamEnd());
        holder.examDuration.setText("Duration: " + sub.getExamDuration() + " mins");

        holder.itemView.setOnClickListener(v -> {
            new android.app.AlertDialog.Builder(context)
                    .setTitle("Start Test")
                    .setMessage("Do you want to start the test for " + sub.getName() + "?")
                    .setPositiveButton("Confirm", (dialog, which) -> {
                        // Navigate to next activity with data
                        android.content.Intent intent = new android.content.Intent(context, QuestionStudentActivity.class);
                        intent.putExtra("name", sub.getName());
                        intent.putExtra("code", sub.getCode());
                        intent.putExtra("test", sub.getTest());
                        intent.putExtra("examStart", sub.getExamStart());
                        intent.putExtra("examEnd", sub.getExamEnd());
                        intent.putExtra("examDuration", sub.getExamDuration());
                        intent.setFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK); // Important if context is not activity
                        context.startActivity(intent);
                    })
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, code, test, examStart, examEnd, examDuration;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvName);
            code = itemView.findViewById(R.id.tvCode);
            test = itemView.findViewById(R.id.tvTest);
            examStart = itemView.findViewById(R.id.tvExamStart);
            examEnd = itemView.findViewById(R.id.tvExamEnd);
            examDuration = itemView.findViewById(R.id.tvDuration);
        }
    }
}
