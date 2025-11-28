package com.example.exam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Login_Activity_admin extends AppCompatActivity {

    Button loginButton,login_student;
    EditText emailEditText, passwordEditText;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_admin);

        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        login_student=findViewById(R.id.student);

        mAuth = FirebaseAuth.getInstance();

        // ✅ Check if admin is already logged in (One-time login logic)
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            Intent intent = new Intent(Login_Activity_admin.this, Home_Activity.class);
            intent.putExtra("adminLog", 101);
            startActivity(intent);
            finish();
            return;
        }



        loginButton.setOnClickListener(view -> loginUser());

       login_student.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent intent = new Intent(Login_Activity_admin.this, Login_Student_Activity.class);
               startActivity(intent);
               finish();
           }
       });


        // checking if user is login
//        loginFirebaseUser currentUser = mAuth.getCurrentUser();
//        if (currentUser != null) {
//            // User is already logged in
//            startActivity(new Intent(Login_Activity_admin.this, Home_Activity.class));
//
//            finish();
//        }


    }private void loginUser() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email and password required", Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser user = mAuth.getCurrentUser();
//                        Toast.makeText(Login_Activity_admin.this, "Login successful!", Toast.LENGTH_SHORT).show();
                        // Navigate to your main activity here
                        Intent intent = new Intent(Login_Activity_admin.this, Home_Activity.class);
                        intent.putExtra("adminLog", 101);

                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(Login_Activity_admin.this, "Authentication failed.", Toast.LENGTH_SHORT).show();
                    }
                });
    }



}