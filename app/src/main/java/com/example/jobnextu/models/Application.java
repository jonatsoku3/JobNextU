package com.example.jobnextu.models;

public class Application {
    private int appId;
    private int jobId;
    private int studentId;
    private String status;
    private String appliedAt;

    public Application(int appId, int jobId, int studentId, String status, String appliedAt) {
        this.appId = appId;
        this.jobId = jobId;
        this.studentId = studentId;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    public int getAppId() {
        return appId;
    }

    public int getJobId() {
        return jobId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStatus() {
        return status;
    }

    public String getAppliedAt() {
        return appliedAt;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
