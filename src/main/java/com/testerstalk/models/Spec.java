package com.testerstalk.models;

import java.util.List;

public class Spec {
    private String title;
    private List<TestResults> tests;

    public Spec() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<TestResults> getTests() {
        return tests;
    }

    public void setTests(List<TestResults> tests) {
        this.tests = tests;
    }

    @Override
    public String toString() {
        return "Spec{" +
                "title='" + title + '\'' +
                ", tests=" + tests +
                '}';
    }
}