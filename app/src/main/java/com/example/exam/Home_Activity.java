package com.example.exam;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Home_Activity extends AppCompatActivity {

    int adminLog = 0;
    int studentLog = 0;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        // Get login flags
        Intent intent = getIntent();
        adminLog = intent.getIntExtra("adminLog", 0);
        studentLog = intent.getIntExtra("studentLog", 0);

        // adding a botttom nav here
         bottomNavigationView = findViewById(R.id.bottom_navigation);

//        // Load the default fragment (AdminHomeFragment)
//        if (savedInstanceState == null) {
//            replaceFragment(new HomeFragment());
//        }
//
//
//        bottomNavigationView.setOnItemSelectedListener(item -> {
//            Fragment selectedFragment;
//            if (item.getItemId() == R.id.history) {
//                selectedFragment = new HistoryFragment();
//            } else if (item.getItemId() == R.id.profile) {
//                selectedFragment = new ProfileFragment();
//            } else {
//                selectedFragment = new HomeFragment();
//            }
//
//            replaceFragment(selectedFragment);
//            return true;
//        });

        if (adminLog == 101) {
            // Admin Navigation
            bottomNavigationView.setOnItemSelectedListener(item -> {
                Fragment selectedFragment;
                if (item.getItemId() == R.id.history) {
                    selectedFragment = new HistoryFragment();
                } else if (item.getItemId() == R.id.profile) {
                    selectedFragment = new ProfileFragment(); // Can make AdminProfileFragment if needed
                } else {
                    selectedFragment = new HomeFragment(); // For admin subject management
                }

                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();

                return true;
            });

            // Default fragment for admin
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();

        }

        else if (studentLog == 100) {
            // Student Navigation
            String name = intent.getStringExtra("name");
            String enrollment = intent.getStringExtra("enrollment");
            String profileImage = intent.getStringExtra("profileImage");

            bottomNavigationView.setOnItemSelectedListener(item -> {
                Fragment selectedFragment;
                if (item.getItemId() == R.id.history) {
                    selectedFragment = new Student_History_Fragment();
                } else if (item.getItemId() == R.id.profile) {
                    // Pass data to ProfileFragment
                    Profile_Student_Fragment profileFragment = new Profile_Student_Fragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("name", name);
                    bundle.putString("enrollment", enrollment);
                    bundle.putString("profileImage", profileImage);
                    profileFragment.setArguments(bundle);
                    selectedFragment = profileFragment;
                } else {
                    selectedFragment = new Student_Home_Fragment(); // For student exam view
                }

                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();

                return true;
            });

            // Default fragment for student
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new Student_Home_Fragment())
                    .commit();
        }


    }


    private void replaceFragment(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);

        // Optionally add to backstack if you want back navigation between fragments
        // transaction.addToBackStack(null);

        transaction.commit();
    }
}