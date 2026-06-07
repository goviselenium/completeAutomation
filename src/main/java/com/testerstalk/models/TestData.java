package com.testerstalk.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Test Data Model
 * Author: Testers Talk
 */
public class TestData {
    
    @JsonProperty("searchKeyword")
    private String searchKeyword;
    
    @JsonProperty("expectedResults")
    private int expectedResults;
    
    @JsonProperty("timeout")
    private int timeout;

    public TestData() {
    }

    public TestData(String searchKeyword, int expectedResults, int timeout) {
        this.searchKeyword = searchKeyword;
        this.expectedResults = expectedResults;
        this.timeout = timeout;
    }

    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
    }

    public int getExpectedResults() {
        return expectedResults;
    }

    public void setExpectedResults(int expectedResults) {
        this.expectedResults = expectedResults;
    }

    public int getTimeout() {
        return timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    @Override
    public String toString() {
        return "TestData{" +
                "searchKeyword='" + searchKeyword + '\'' +
                ", expectedResults=" + expectedResults +
                ", timeout=" + timeout +
                '}';
    }
}
