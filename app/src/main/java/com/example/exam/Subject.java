package com.example.exam;

public class Subject {
    private String id;
    private String name;
    private String code;
    private String examStart;
    private String examEnd;
    private int examDuration;

    // Required empty constructor for Firebase
    public Subject() {
    }

    public Subject(String id, String name, String code, String examStart, String examEnd, int examDuration) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.examStart = examStart;
        this.examEnd = examEnd;
        this.examDuration = examDuration;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getExamStart() {
        return examStart;
    }

    public void setExamStart(String examStart) {
        this.examStart = examStart;
    }

    public String getExamEnd() {
        return examEnd;
    }

    public void setExamEnd(String examEnd) {
        this.examEnd = examEnd;
    }

    public int getExamDuration() {
        return examDuration;
    }

    public void setExamDuration(int examDuration) {
        this.examDuration = examDuration;
    }
}