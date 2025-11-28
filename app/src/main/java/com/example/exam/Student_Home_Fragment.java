package com.example.exam;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
//import android.widget.SearchView;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import androidx.appcompat.widget.SearchView; // ✅ CORRECT


public class Student_Home_Fragment extends Fragment {

    private RecyclerView rvSubjects;
    private TotalSubStudentAdapter adapter;
    private ArrayList<TotalSub> subjectList;
    private SearchView searchView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_student__home_, container, false);

        searchView = view.findViewById(R.id.search_view);
        rvSubjects = view.findViewById(R.id.rv_subjects);
        rvSubjects.setLayoutManager(new GridLayoutManager(getContext(), 2));

        subjectList = new ArrayList<>();
        adapter = new TotalSubStudentAdapter(getContext(), subjectList);
        rvSubjects.setAdapter(adapter);

        fetchSubjects();

        // 🔍 Setup search filter
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filter(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });

        return view;
    }

    private void fetchSubjects() {
        FirebaseDatabase.getInstance().getReference("TotalSubjects")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        subjectList.clear();
                        for (DataSnapshot subSnap : snapshot.getChildren()) {
                            TotalSub sub = subSnap.getValue(TotalSub.class);
                            if (sub != null) {
                                subjectList.add(sub);
                            }
                        }
                        adapter.updateData(subjectList); // 🆕 use update method
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(getContext(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
