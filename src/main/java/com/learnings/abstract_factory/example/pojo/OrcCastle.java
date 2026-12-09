package com.learnings.abstract_factory.example.pojo;

public class OrcCastle implements Castle{

    private static final String DESCRIPTION = "This is Orc Castle";

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
