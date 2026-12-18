package com.example.jobnextu.models;

public class Job {
    private int jobId;
    private int ownerId;
    private String title;
    private String description;
    private String salary;
    private String location;
    private String createdAt;

    public Job(int jobId, int ownerId, String title, String description, String salary, String location, String createdAt) {
        this.jobId = jobId;
        this.ownerId = ownerId;
        this.title = title;
        this.description = description;
        this.salary = salary;
        this.location = location;
        this.createdAt = createdAt;
    }

    public int getJobId() {
        return jobId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getSalary() {
        return salary;
    }

    public String getLocation() {
        return location;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
