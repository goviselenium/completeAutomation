package com.testerstalk.models;

import java.util.List;

public class TestResults {
    private List<TestResultReport> results;

    public TestResults() {
    }

    public List<TestResultReport> getResults() {
        return results;
    }

    public void setResults(List<TestResultReport> results) {
        this.results = results;
    }

    @Override
    public String toString() {
        return "TestResults{" +
                "results=" + results +
                '}';
    }
}