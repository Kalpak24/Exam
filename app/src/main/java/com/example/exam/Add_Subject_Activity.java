package com.example.exam;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;
import java.util.Locale;

public class Add_Subject_Activity extends AppCompatActivity {

    // firebase realtime

    EditText sub_name,sub_code,sub_start,sub_end,sub_duration;
    Button saveButton,start_time,end_time;


    private boolean isEdit = false;
    private String subjectId = null;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_subject);

        sub_name = findViewById(R.id.et_subject_name);
        sub_code = findViewById(R.id.et_subject_code);
        sub_duration = findViewById(R.id.et_exam_duration);

        start_time=findViewById(R.id.btn_start_time);
        end_time=findViewById(R.id.btn_end_time);

        sub_start=findViewById(R.id.et_start_time);
        sub_end = findViewById(R.id.et_end_time);

        saveButton=findViewById(R.id.btn_submit_subject);

        start_time.setOnClickListener(view -> showTimePicker(sub_start));
        end_time.setOnClickListener(view -> showTimePicker(sub_end));

        saveButton.setOnClickListener(view -> saveSubject());


        // Get intent extras
        isEdit = getIntent().getBooleanExtra("isEdit", false);
        if (isEdit) {
            subjectId = getIntent().getStringExtra("subjectId"); // GETTING subjectId!
            sub_name.setText(getIntent().getStringExtra("name"));
            sub_code.setText(getIntent().getStringExtra("code"));
            sub_start.setText(getIntent().getStringExtra("start"));
            sub_end.setText(getIntent().getStringExtra("end"));
            sub_duration.setText(String.valueOf(getIntent().getIntExtra("duration", 0)));
        }

    }

    private void saveSubject() {
        String name = sub_name.getText().toString().trim();
        String code = sub_code.getText().toString().trim();
        String startTime = sub_start.getText().toString().trim();
        String endTime = sub_end.getText().toString().trim();
        String durationStr = sub_duration.getText().toString().trim();

        if (name.isEmpty() || code.isEmpty() || startTime.isEmpty() || endTime.isEmpty() || durationStr.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int duration = Integer.parseInt(durationStr);
        DatabaseReference databaseRef = FirebaseDatabase.getInstance().getReference("Subjects");

        if (isEdit && subjectId != null) {
            // ✅ Update existing subject
            Subject subject = new Subject(subjectId, name, code, startTime, endTime, duration);
            databaseRef.child(subjectId).setValue(subject)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Subject updated successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else {
            // ➕ Add new subject
            String newId = databaseRef.push().getKey();
            Subject subject = new Subject(newId, name, code, startTime, endTime, duration);
            if (newId != null) {
                databaseRef.child(newId).setValue(subject)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(this, "Subject saved successfully", Toast.LENGTH_SHORT).show();
                            finish();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }
        }
    }
    private void showTimePicker(EditText targetEditText) {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute1) -> {
                    String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute1);
                    targetEditText.setText(time);
                },
                hour,
                minute,
                true); // 24 hour format
        timePickerDialog.show();
    }
}