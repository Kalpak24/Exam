package com.example.exam;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Login_Student_Activity extends AppCompatActivity {

    private EditText enrollmentEditText, passwordEditText;
    private Button loginButton, registerButton;

    private static final String TAG = "StudentLogin";
    private static final String PREFS_NAME = "StudentPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_student);

        enrollmentEditText = findViewById(R.id.enrollmentEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.btn_register);

        // ✅ Check if already logged in
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        if (prefs.getBoolean("isLoggedIn", false)) {
            Intent intent = new Intent(Login_Student_Activity.this, Home_Activity.class);
            intent.putExtra("studentLog", 100);
            intent.putExtra("enrollment", prefs.getString("enrollment", ""));
            intent.putExtra("name", prefs.getString("name", ""));
            intent.putExtra("profileImage", prefs.getString("profileImage", ""));
            startActivity(intent);
            finish();
            return;
        }

        loginButton.setOnClickListener(view -> loginUser());

        registerButton.setOnClickListener(view -> {
            Intent intent = new Intent(Login_Student_Activity.this, RegisterActivityS.class);
            startActivity(intent);
            finish();
        });
    }

    private void loginUser() {
        String enteredEnrollment = enrollmentEditText.getText().toString().trim();
        String enteredPassword = passwordEditText.getText().toString().trim();

        if (enteredEnrollment.isEmpty() || enteredPassword.isEmpty()) {
            Toast.makeText(this, "Please enter both enrollment and password", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseDatabase.getInstance().getReference("Users")
                .orderByChild("enrollment")
                .equalTo(enteredEnrollment)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                                String password = userSnapshot.child("password").getValue(String.class);
                                if (enteredPassword.equals(password)) {

                                    // ✅ Login successful
                                    String name = userSnapshot.child("name").getValue(String.class);
                                    String profileImage = userSnapshot.child("profileImage").getValue(String.class);

                                    Log.d(TAG, "Login Success");
                                    Log.d(TAG, "Enrollment: " + enteredEnrollment);
                                    Log.d(TAG, "Name: " + name);
                                    Log.d(TAG, "Profile Image: " + (profileImage != null ? profileImage.substring(0, 30) + "..." : "null"));

                                    // ✅ Save login session
                                    SharedPreferences prefs1 = getSharedPreferences("StudentPrefs", MODE_PRIVATE);
                                    SharedPreferences.Editor editor = prefs1.edit();
                                    editor.putBoolean("isLoggedIn", true);
                                    editor.putString("enrollment", enteredEnrollment);
                                    editor.putString("name", name);
                                    editor.putString("profileImage", profileImage);
                                    editor.apply(); // ✅ Save the preferences

                                    // ✅ Go to HomeActivity
                                    Intent intent = new Intent(Login_Student_Activity.this, Home_Activity.class);
                                    intent.putExtra("studentLog", 100);
                                    intent.putExtra("enrollment", enteredEnrollment);
                                    intent.putExtra("name", name);
                                    intent.putExtra("profileImage", profileImage);

                                    startActivity(intent);
                                    finish();
                                    return;
                                } else {
                                    Toast.makeText(Login_Student_Activity.this, "Incorrect password", Toast.LENGTH_SHORT).show();
                                }
                            }
                        } else {
                            Toast.makeText(Login_Student_Activity.this, "Enrollment number not found", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(Login_Student_Activity.this, "Database error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        Log.e(TAG, "Firebase error: " + error.getMessage());
                    }
                });
    }
}
