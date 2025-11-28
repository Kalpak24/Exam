package com.example.exam;

public class HistoryModel {
    String testId;
    int total, correct, wrong;
    long timestamp;

    public HistoryModel() {}

    public HistoryModel(String testId, int total, int correct, int wrong, long timestamp) {
        this.testId = testId;
        this.total = total;
        this.correct = correct;
        this.wrong = wrong;
        this.timestamp = timestamp;
    }

    public String getTestId() { return testId; }
    public int getTotal() { return total; }
    public int getCorrect() { return correct; }
    public int getWrong() { return wrong; }
    public long getTimestamp() { return timestamp; }
}
