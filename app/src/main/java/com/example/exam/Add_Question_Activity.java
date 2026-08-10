package com.example.exam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Add_Question_Activity extends AppCompatActivity {

    EditText et_question, et_optionA, et_optionB, et_optionC, et_optionD, etcorrect_answer;
    Button submit;
    String subjectId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_question);

        // Handle window insets for EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get subjectId from Intent
        subjectId = getIntent().getStringExtra("subjectId");
        if (subjectId == null) {
            // Fallback for testing or if not provided
            subjectId = "default_subject";
        }

        et_question = findViewById(R.id.et_question);
        et_optionA = findViewById(R.id.et_optionA);
        et_optionB = findViewById(R.id.et_optionB);
        et_optionC = findViewById(R.id.et_optionC);
        et_optionD = findViewById(R.id.et_optionD);
        etcorrect_answer = findViewById(R.id.et_correct_answer);
        submit = findViewById(R.id.btn_submit_question);

        submit.setOnClickListener(view -> saveQuestion());
    }

    private void saveQuestion() {
        String question = et_question.getText().toString().trim();
        String optionA = et_optionA.getText().toString().trim();
        String optionB = et_optionB.getText().toString().trim();
        String optionC = et_optionC.getText().toString().trim();
        String optionD = et_optionD.getText().toString().trim();
        String correctAnswer = etcorrect_answer.getText().toString().trim();

        if (question.isEmpty() || optionA.isEmpty() || optionB.isEmpty() || optionC.isEmpty() ||
                optionD.isEmpty() || correctAnswer.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        QuestionModel model = new QuestionModel(question, optionA, optionB, optionC, optionD, correctAnswer);

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Questions").child(subjectId);
        String questionId = ref.push().getKey();

        if (questionId != null) {
            ref.child(questionId).setValue(model)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Question Added", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }
}
