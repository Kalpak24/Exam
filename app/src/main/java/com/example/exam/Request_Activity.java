package com.example.exam;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.*;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.*;

public class Request_Activity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    EditText etEnrollment, etDescription;
    ImageView ivSelectedImage;
    Button btnChooseImage, btnSubmit;

    Bitmap selectedBitmap = null; // Store the selected bitmap

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_request);

        etEnrollment = findViewById(R.id.et_enrollment_number);
        etDescription = findViewById(R.id.et_description);
        ivSelectedImage = findViewById(R.id.iv_selected_image);
        btnChooseImage = findViewById(R.id.btn_choose_image);
        btnSubmit = findViewById(R.id.btn_submit_report);

        btnChooseImage.setOnClickListener(v -> openImagePicker());

        btnSubmit.setOnClickListener(v -> submitReport());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri imageUri = data.getData();
            try {
                selectedBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                ivSelectedImage.setImageBitmap(selectedBitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

//    private void submitReport() {
//        String enrollment = etEnrollment.getText().toString().trim();
//        String description = etDescription.getText().toString().trim();
//
//        if (enrollment.isEmpty() || description.isEmpty()) {
//            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        String imageBase64 = "";
//        if (selectedBitmap != null) {
//            imageBase64 = bitmapToBase64(selectedBitmap);
//        }
//
//        String reportId = FirebaseDatabase.getInstance().getReference().child("Reports").push().getKey();
//
//        String studentId = "userID1"; // Replace with actual user ID from login/session
//
//        String timestamp = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(new Date());
//
//        Map<String, Object> reportMap = new HashMap<>();
//        reportMap.put("enrollmentNumber", enrollment);
//        reportMap.put("description", description);
//        reportMap.put("imageUrl", imageBase64); // Base64 encoded image
//        reportMap.put("studentId", studentId);
//        reportMap.put("timestamp", timestamp);
//
//        if (reportId != null) {
//            FirebaseDatabase.getInstance().getReference().child("Reports").child(reportId)
//                    .setValue(reportMap)
//                    .addOnSuccessListener(unused -> {
//                        Toast.makeText(this, "Report submitted", Toast.LENGTH_SHORT).show();
//                        finish();
//                    })
//                    .addOnFailureListener(e -> {
//                        Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
//                    });
//        }
//    }
private void submitReport() {
    String enrollment = etEnrollment.getText().toString().trim();
    String description = etDescription.getText().toString().trim();

    if (enrollment.isEmpty() || description.isEmpty()) {
        Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
        return;
    }

    String reportId = FirebaseDatabase.getInstance().getReference().child("Reports").push().getKey();
    String studentId = "userID1"; // Replace with actual user ID
    String timestamp = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).format(new Date());

    if (selectedBitmap != null) {
        // Convert bitmap to byte array
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        selectedBitmap.compress(Bitmap.CompressFormat.JPEG, 50, baos);
        byte[] data = baos.toByteArray();

        // Create Firebase Storage path
        String imagePath = "report_images/" + reportId + ".jpg";

        FirebaseStorage.getInstance().getReference(imagePath)
                .putBytes(data)
                .addOnSuccessListener(taskSnapshot -> {
                    taskSnapshot.getStorage().getDownloadUrl().addOnSuccessListener(uri -> {
                        // ✅ Now add to database
                        saveReportToDatabase(reportId, enrollment, description, uri.toString(), studentId, timestamp);
                    });
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Image upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });

    } else {
        // No image selected, just save the report with empty imageUrl
        saveReportToDatabase(reportId, enrollment, description, "", studentId, timestamp);
    }
}

    private void saveReportToDatabase(String reportId, String enrollment, String description,
                                      String imageUrl, String studentId, String timestamp) {

        Map<String, Object> reportMap = new HashMap<>();
        reportMap.put("enrollmentNumber", enrollment);
        reportMap.put("description", description);
        reportMap.put("imageUrl", imageUrl); // Now it's a URL, not base64
        reportMap.put("studentId", studentId);
        reportMap.put("timestamp", timestamp);

        FirebaseDatabase.getInstance().getReference().child("Reports").child(reportId)
                .setValue(reportMap)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Report submitted successfully", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Database failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
    private String bitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 40, baos); // Compress to reduce size
        byte[] imageBytes = baos.toByteArray();
        return Base64.encodeToString(imageBytes, Base64.DEFAULT);
    }
}