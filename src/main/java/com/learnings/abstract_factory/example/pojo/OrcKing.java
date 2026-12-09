package com.learnings.abstract_factory.example.pojo;

public class OrcKing implements King {

    private final static String DESCRIPTION = "This is OrcKing!";

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
