package com.example.exam;//package com.example.exam;

import android.app.AlertDialog;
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

public class TotalSubStudentAdapter extends RecyclerView.Adapter<TotalSubStudentAdapter.TotalSubViewHolder> {

    Context context;
    ArrayList<TotalSub> list;
    ArrayList<TotalSub> fullList;

    public TotalSubStudentAdapter(Context context, ArrayList<TotalSub> list) {
        this.context = context;
        this.list = new ArrayList<>(list);
        this.fullList = new ArrayList<>(list);
    }

    public void updateData(ArrayList<TotalSub> newList) {
        this.list = new ArrayList<>(newList);
        this.fullList = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    public void filter(String text) {
        list.clear();
        if (text.isEmpty()) {
            list.addAll(fullList);
        } else {
            text = text.toLowerCase();
            for (TotalSub item : fullList) {
                if (item.getSubjectName().toLowerCase().contains(text) ||
                        item.getSubjectCode().toLowerCase().contains(text)) {
                    list.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TotalSubViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_subject_total, parent, false);
        return new TotalSubViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TotalSubViewHolder holder, int position) {
        TotalSub subject = list.get(position);
        holder.name.setText(subject.getSubjectName());
        holder.code.setText(subject.getSubjectCode());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, StudentSubjectActivity.class); // replace with your target activity
                intent.putExtra("subjectName", subject.getSubjectName());
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class TotalSubViewHolder extends RecyclerView.ViewHolder {
        TextView name, code;

        public TotalSubViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvSubjectName);
            code = itemView.findViewById(R.id.tvSubjectCode);
        }
    }
}
