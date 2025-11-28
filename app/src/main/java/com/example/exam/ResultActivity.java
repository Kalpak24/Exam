package com.example.exam;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvTotal, tvCorrect, tvWrong, tvTestId, tvEnrollment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvTotal = findViewById(R.id.tvTotal);
        tvCorrect = findViewById(R.id.tvCorrect);
        tvWrong = findViewById(R.id.tvWrong);
        tvTestId = findViewById(R.id.tvTestId);
        tvEnrollment = findViewById(R.id.tvEnrollment);

        int total = getIntent().getIntExtra("total", 0);
        int correct = getIntent().getIntExtra("correct", 0);
        int wrong = getIntent().getIntExtra("wrong", 0);
        String testId = getIntent().getStringExtra("testId");

        // Retrieve enrollment from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("StudentPrefs", MODE_PRIVATE);
        String enrollment = prefs.getString("enrollment", "N/A");

        tvTotal.setText("Total Questions: " + total);
        tvCorrect.setText("Correct Answers: " + correct);
        tvWrong.setText("Wrong Answers: " + wrong);
        tvTestId.setText("Test ID: " + testId);
        tvEnrollment.setText("Enrollment No: " + enrollment);
    }
}
