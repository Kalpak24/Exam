package com.example.exam;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    private RecyclerView rvSubjects;
    private TotalSubAdapter adapter;
    private ArrayList<TotalSub> subjectList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvSubjects = view.findViewById(R.id.rv_subjects);
        rvSubjects.setLayoutManager(new GridLayoutManager(getContext(), 2)); // 2 columns

        subjectList = new ArrayList<>();
        adapter = new TotalSubAdapter(getContext(), subjectList);
        rvSubjects.setAdapter(adapter);

        fetchSubjects();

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
                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(getContext(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}