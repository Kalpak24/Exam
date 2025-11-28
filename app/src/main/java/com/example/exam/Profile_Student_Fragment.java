package com.example.exam;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;

public class Profile_Student_Fragment extends Fragment {

    private TextView nameTextView, enrollmentTextView;
    private ImageView profileImageView;
    private Button logoutButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile__student_, container, false);

        nameTextView = view.findViewById(R.id.tv_name);
        enrollmentTextView = view.findViewById(R.id.tv_enrollment);
        profileImageView = view.findViewById(R.id.iv_profile_image);
        logoutButton = view.findViewById(R.id.btn_logout);

        Bundle args = getArguments();
        if (args != null) {
            String name = args.getString("name");
            String enrollment = args.getString("enrollment");
            String profileImage = args.getString("profileImage");

            nameTextView.setText(name);
            enrollmentTextView.setText(enrollment);

            Glide.with(requireContext())
                    .load(profileImage)
                    .into(profileImageView);
        }

        logoutButton.setOnClickListener(v -> {
            // Clear login session
            SharedPreferences prefs = requireActivity().getSharedPreferences("StudentPrefs", getContext().MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            Toast.makeText(getContext(), "Logged out successfully", Toast.LENGTH_SHORT).show();

            // Redirect to login screen
            Intent intent = new Intent(getActivity(), Login_Student_Activity.class);
            startActivity(intent);
            requireActivity().finish();
        });

        return view;
    }
}
