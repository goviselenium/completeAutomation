package com.testerstalk.models;

public class TestResultReport {
    private String title;
    private String status;

    public TestResultReport() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TestResultReport{" +
                "title='" + title + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}