package com.example.exam;

public class UserModel {
    public String name;
    public String enrollmentNumber;
    public String profilePic;
    public String password;
    public String role;

    public UserModel() {}

    public UserModel(String name, String enrollmentNumber, String profilePic, String password, String role) {
        this.name = name;
        this.enrollmentNumber = enrollmentNumber;
        this.profilePic = profilePic;
        this.password = password;
        this.role = role;
    }
}