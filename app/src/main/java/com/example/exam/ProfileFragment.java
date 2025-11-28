package com.example.exam;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class ProfileFragment extends Fragment {

    Button btnAddSubject;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        btnAddSubject = view.findViewById(R.id.btn_add_subject);

        btnAddSubject.setOnClickListener(v -> showAddSubjectDialog());

        return view;
    }

    private void showAddSubjectDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Add Subject");

        // Create layout for input fields
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        EditText etSubjectName = new EditText(requireContext());
        etSubjectName.setHint("Subject Name");
        layout.addView(etSubjectName);

        EditText etSubjectCode = new EditText(requireContext());
        etSubjectCode.setHint("Subject Code");
        etSubjectCode.setInputType(InputType.TYPE_CLASS_TEXT);
        layout.addView(etSubjectCode);

        builder.setView(layout);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String subjectName = etSubjectName.getText().toString().trim();
            String subjectCode = etSubjectCode.getText().toString().trim();

            if (subjectName.isEmpty() || subjectCode.isEmpty()) {
                Toast.makeText(requireContext(), "All fields required", Toast.LENGTH_SHORT).show();
                return;
            }

            addSubjectToFirebase(subjectName, subjectCode);
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.show();
    }

    private void addSubjectToFirebase(String subjectName, String subjectCode) {
        String subjectId = FirebaseDatabase.getInstance().getReference("TotalSubjects").push().getKey();

        if (subjectId == null) return;

        HashMap<String, Object> subjectMap = new HashMap<>();
        subjectMap.put("subjectName", subjectName);
        subjectMap.put("subjectCode", subjectCode);

        FirebaseDatabase.getInstance().getReference("TotalSubjects")
                .child(subjectId)
                .setValue(subjectMap)
                .addOnSuccessListener(unused ->
                        Toast.makeText(requireContext(), "Subject added successfully", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(requireContext(), "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}