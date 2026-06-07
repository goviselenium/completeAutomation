package com.testerstalk.models;

public class Module1TestDataContainer {
    private Module1TestData module1TestData;

    public Module1TestDataContainer() {
    }

    public Module1TestData getModule1TestData() {
        return module1TestData;
    }

    public void setModule1TestData(Module1TestData module1TestData) {
        this.module1TestData = module1TestData;
    }

    @Override
    public String toString() {
        return "Module1TestDataContainer{" +
                "module1TestData=" + module1TestData +
                '}';
    }
}