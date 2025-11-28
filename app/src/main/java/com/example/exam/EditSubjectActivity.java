// EditSubjectActivity.java - Edit subject UI and logic
package com.example.exam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class EditSubjectActivity extends AppCompatActivity {

    EditText etName, etCode, etStart, etEnd, etDuration;
    Button btnUpdate;
    String subjectId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_subject);

        etName = findViewById(R.id.et_subject_name);
        etCode = findViewById(R.id.et_subject_code);
        etStart = findViewById(R.id.et_start_time);
        etEnd = findViewById(R.id.et_end_time);
        etDuration = findViewById(R.id.et_exam_duration);
        btnUpdate = findViewById(R.id.btn_update_subject);

        subjectId = getIntent().getStringExtra("subjectId");



        btnUpdate.setOnClickListener(v -> updateSubject());
    }

    private void updateSubject() {
        String name = etName.getText().toString().trim();
        String code = etCode.getText().toString().trim();
        String start = etStart.getText().toString().trim();
        String end = etEnd.getText().toString().trim();
        int duration = Integer.parseInt(etDuration.getText().toString().trim());

        DatabaseReference subjectRef = FirebaseDatabase.getInstance()
                .getReference("Subjects").child(subjectId);

        Subject updatedSubject = new Subject(subjectId, name, code, start, end, duration);

        subjectRef.setValue(updatedSubject)
                .addOnSuccessListener(unused -> Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Failed", Toast.LENGTH_SHORT).show());
    }
}

