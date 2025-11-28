package com.example.exam;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class QuestionStudentActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<QuestionModel> list;
    QuestionAdapter adapter;
    Button btnSubmit;
    TextView tvTimer;

    CountDownTimer countDownTimer;
    long timeInMillis;

    String testId;
    String enrollment;

    boolean isSubmitted = false; // Flag to prevent multiple submissions

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_student);

        recyclerView = findViewById(R.id.questionRecyclerView);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvTimer = findViewById(R.id.tvTimer);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        list = new ArrayList<>();
        adapter = new QuestionAdapter(this, list);
        recyclerView.setAdapter(adapter);

        // Get testId and duration from Intent
        testId = getIntent().getStringExtra("test");
        int examDuration = getIntent().getIntExtra("examDuration", 1);
        startReverseTimer(examDuration);

        // Get enrollment from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("StudentPrefs", MODE_PRIVATE);
        enrollment = prefs.getString("enrollment", "");

        // Submit button click
        btnSubmit.setOnClickListener(v -> submitTest());

        // Load Questions from Firebase
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Questions").child(testId);
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    QuestionModel q = data.getValue(QuestionModel.class);
                    list.add(q);
                }
                adapter = new QuestionAdapter(QuestionStudentActivity.this, list);
                recyclerView.setAdapter(adapter);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(QuestionStudentActivity.this, "Error loading questions", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startReverseTimer(int minutes) {
        timeInMillis = minutes * 60 * 1000;

        countDownTimer = new CountDownTimer(timeInMillis, 1000) {
            public void onTick(long millisUntilFinished) {
                int minutes = (int) (millisUntilFinished / 1000) / 60;
                int seconds = (int) (millisUntilFinished / 1000) % 60;
                String time = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
                tvTimer.setText("Time Left: " + time);
            }

            public void onFinish() {
                tvTimer.setText("Time's up!");
                if (!isSubmitted && !isFinishing()) {
                    submitTest(); // Auto-submit
                }
            }
        }.start();
    }

    private void submitTest() {
        if (isSubmitted) return;

        isSubmitted = true;
        btnSubmit.setEnabled(false);
        btnSubmit.setText("Submitting...");

        int total = adapter.getTotalCount();
        int correct = adapter.getCorrectCount();
        int wrong = total - correct;

//        Toast.makeText(this, "Correct: " + correct + " / " + total, Toast.LENGTH_LONG).show();

        // Upload result
        uploadResultToFirebase(enrollment, testId, total, correct, wrong);

        // Move to result screen
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("total", total);
        intent.putExtra("correct", correct);
        intent.putExtra("wrong", wrong);
        intent.putExtra("testId", testId);
        startActivity(intent);
        finish();
    }

    private void uploadResultToFirebase(String enrollment, String testId, int total, int correct, int wrong) {
        DatabaseReference resultRef = FirebaseDatabase.getInstance()
                .getReference("result")
                .child(enrollment)
                .child(testId);

        HashMap<String, Object> resultMap = new HashMap<>();
        resultMap.put("total", total);
        resultMap.put("correct", correct);
        resultMap.put("wrong", wrong);
        resultMap.put("timestamp", System.currentTimeMillis()); // Optional

        resultRef.setValue(resultMap)
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(this, "Result submitted!", Toast.LENGTH_SHORT).show()
                ).addOnFailureListener(e ->
                        Toast.makeText(this, "Failed to submit result", Toast.LENGTH_SHORT).show()
                );
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
    }
}
