package com.example.exam;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class StudentSubjectActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentSubjectAdapter adapter;
    private ArrayList<TotalSub> subjectDetailList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_subject);

        recyclerView = findViewById(R.id.recyclerViewSubjects);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        subjectDetailList = new ArrayList<>();
        adapter = new StudentSubjectAdapter(this, subjectDetailList);
        recyclerView.setAdapter(adapter);

        String subjectName = getIntent().getStringExtra("subjectName");
        if (subjectName != null) {
            fetchSubjectDetails(subjectName);
        } else {
            Toast.makeText(this, "Subject name not found!", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchSubjectDetails(String subjectName) {
        FirebaseDatabase.getInstance().getReference("Subjects").child(subjectName)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        subjectDetailList.clear();
                        for (DataSnapshot data : snapshot.getChildren()) {
                            TotalSub subject = data.getValue(TotalSub.class);
                            if (subject != null) {
                                subjectDetailList.add(subject);
                            }
                        }
                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(StudentSubjectActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
