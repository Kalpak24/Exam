package com.example.exam;//package com.example.exam;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TotalSubAdapter extends RecyclerView.Adapter<TotalSubAdapter.TotalSubViewHolder> {

    Context context;
    ArrayList<TotalSub> list;

    public TotalSubAdapter(Context context, ArrayList<TotalSub> list) {
        this.context = context;
        this.list = list;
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

        holder.itemView.setOnClickListener(v -> showPopup(subject.getSubjectName(), subject.getSubjectCode()));
    }

    private void showPopup(String subjectName, String subjectCode) {
        View popupView = LayoutInflater.from(context).inflate(R.layout.popup_subject_info, null);

        TextView tvSubjectName = popupView.findViewById(R.id.tv_subject_name);
        TextView tvSubjectCode = popupView.findViewById(R.id.tv_subject_code);
        Button btnClose = popupView.findViewById(R.id.btn_close);

        tvSubjectName.setText("Subject Name: " + subjectName);
        tvSubjectCode.setText("Subject Code: " + subjectCode);

        AlertDialog dialog = new AlertDialog.Builder(context)
                .setView(popupView)
                .create();

        dialog.show();

        btnClose.setOnClickListener(v -> dialog.dismiss());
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