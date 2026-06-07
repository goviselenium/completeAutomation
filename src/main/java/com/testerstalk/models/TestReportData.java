package com.testerstalk.models;

import java.util.List;

public class TestReportData {
    private Object config;
    private List<Suite> suites;
    private Object errors;
    private Object stats;

    public TestReportData() {
    }

    public Object getConfig() {
        return config;
    }

    public void setConfig(Object config) {
        this.config = config;
    }

    public List<Suite> getSuites() {
        return suites;
    }

    public void setSuites(List<Suite> suites) {
        this.suites = suites;
    }

    public Object getErrors() {
        return errors;
    }

    public void setErrors(Object errors) {
        this.errors = errors;
    }

    public Object getStats() {
        return stats;
    }

    public void setStats(Object stats) {
        this.stats = stats;
    }

    @Override
    public String toString() {
        return "TestReportData{" +
                "config=" + config +
                ", suites=" + suites +
                ", errors=" + errors +
                ", stats=" + stats +
                '}';
    }
}