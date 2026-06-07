package com.testerstalk.models;

import java.util.List;

public class Suite {
    private String title;
    private String file;
    private List<Spec> specs;

    public Suite() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public List<Spec> getSpecs() {
        return specs;
    }

    public void setSpecs(List<Spec> specs) {
        this.specs = specs;
    }

    @Override
    public String toString() {
        return "Suite{" +
                "title='" + title + '\'' +
                ", file='" + file + '\'' +
                ", specs=" + specs +
                '}';
    }
}