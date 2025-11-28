package com.example.exam;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.IOException;
import java.util.HashMap;

public class RegisterActivityS extends AppCompatActivity {

    private static final int PICK_IMAGE = 1;

    EditText etName, etEnrollment, etPassword;
    ImageView ivProfile;
    Button btnRegister;

    Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_s);

        etName = findViewById(R.id.et_name);
        etEnrollment = findViewById(R.id.et_enrollment);
        etPassword = findViewById(R.id.et_password);
        ivProfile = findViewById(R.id.iv_profile);
        btnRegister = findViewById(R.id.btn_register);

        ivProfile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE);
        });

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String enroll = etEnrollment.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || enroll.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (imageUri == null) {
                Toast.makeText(this, "Please select a profile image", Toast.LENGTH_SHORT).show();
                return;
            }

            uploadImageToStorage(name, enroll, password);
        });
    }

    private void uploadImageToStorage(String name, String enroll, String password) {
        ProgressDialog dialog = new ProgressDialog(this);
        dialog.setMessage("Registering...");
        dialog.setCancelable(false);
        dialog.show();

        StorageReference storageRef = FirebaseStorage.getInstance().getReference()
                .child("profile_images")
                .child(enroll + ".jpg");

        storageRef.putFile(imageUri)
                .addOnSuccessListener(taskSnapshot -> storageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                    String imageUrl = uri.toString();
                    registerStudent(name, enroll, password, imageUrl, dialog);
                }))
                .addOnFailureListener(e -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Image upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void registerStudent(String name, String enroll, String password, String imageUrl, ProgressDialog dialog) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("enrollment", enroll);
        map.put("password", password);
        map.put("profileImage", imageUrl);

        FirebaseDatabase.getInstance().getReference()
                .child("Users")
                .child(enroll)
                .setValue(map)
                .addOnSuccessListener(unused -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Registered successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(RegisterActivityS.this, Login_Student_Activity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    dialog.dismiss();
                    Toast.makeText(this, "Registration failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            ivProfile.setImageURI(imageUri);
        }
    }
}