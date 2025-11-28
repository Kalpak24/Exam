package com.example.exam;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class Student_History_Adapter extends RecyclerView.Adapter<Student_History_Adapter.ViewHolder> {

    ArrayList<HistoryModel> list;

    public Student_History_Adapter(ArrayList<HistoryModel> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTestId, tvTotal, tvCorrect, tvWrong, tvTimestamp;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTestId = itemView.findViewById(R.id.tvTestId);
            tvTotal = itemView.findViewById(R.id.tvTotal);
            tvCorrect = itemView.findViewById(R.id.tvCorrect);
            tvWrong = itemView.findViewById(R.id.tvWrong);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
        }
    }

    @NonNull
    @Override
    public Student_History_Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.history_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Student_History_Adapter.ViewHolder holder, int position) {
        HistoryModel model = list.get(position);
        holder.tvTestId.setText("Test ID: " + model.getTestId());
        holder.tvTotal.setText("Total: " + model.getTotal());
        holder.tvCorrect.setText("Correct: " + model.getCorrect());
        holder.tvWrong.setText("Wrong: " + model.getWrong());

        String date = new SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.getDefault())
                .format(new Date(model.getTimestamp()));
        holder.tvTimestamp.setText("Taken On: " + date);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
