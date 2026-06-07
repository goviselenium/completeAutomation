package com.testerstalk.models;

/**
 * Test Result Model
 * Author: Testers Talk
 */
public class TestResult {
    
    private String testName;
    private String status;
    private String errorMessage;
    private long executionTime;

    public TestResult() {
    }

    public TestResult(String testName, String status, String errorMessage, long executionTime) {
        this.testName = testName;
        this.status = status;
        this.errorMessage = errorMessage;
        this.executionTime = executionTime;
    }

    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    @Override
    public String toString() {
        return "TestResult{" +
                "testName='" + testName + '\'' +
                ", status='" + status + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", executionTime=" + executionTime +
                '}';
    }
}
