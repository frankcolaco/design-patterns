package com.learnings.abstract_factory.example.pojo;

public class OrcArmy implements Army{

    private static final String DESCRIPTION = "This is Orc Army";
    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
