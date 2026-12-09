package com.learnings.abstract_factory.example.pojo;

public class ElfArmy implements Army{

    private static final String DESCRIPTION = "This is Elven Army";

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
