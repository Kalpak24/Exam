package com.example.exam;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class Student_History_Fragment extends Fragment {

    RecyclerView recyclerView;
    ArrayList<HistoryModel> historyList;
    Student_History_Adapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_student__history_, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        recyclerView = view.findViewById(R.id.historyRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        historyList = new ArrayList<>();
        adapter = new Student_History_Adapter(historyList);
        recyclerView.setAdapter(adapter);

        SharedPreferences prefs = getContext().getSharedPreferences("StudentPrefs", getContext().MODE_PRIVATE);
        String enrollment = prefs.getString("enrollment", "");

        if (enrollment.isEmpty()) {
            Toast.makeText(getContext(), "Enrollment not found", Toast.LENGTH_SHORT).show();
            return;
        }

        DatabaseReference ref = FirebaseDatabase.getInstance()
                .getReference("result").child(enrollment);

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                historyList.clear();
                for (DataSnapshot testSnap : snapshot.getChildren()) {
                    String testId = testSnap.getKey();
                    int total = testSnap.child("total").getValue(Integer.class);
                    int correct = testSnap.child("correct").getValue(Integer.class);
                    int wrong = testSnap.child("wrong").getValue(Integer.class);
                    long timestamp = testSnap.child("timestamp").getValue(Long.class);

                    historyList.add(new HistoryModel(testId, total, correct, wrong, timestamp));
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Error loading history", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
