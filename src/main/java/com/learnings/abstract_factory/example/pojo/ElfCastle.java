package com.learnings.abstract_factory.example.pojo;

public class ElfCastle implements Castle{

    private static final String DESCRIPTION = "This is Elven castle";

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
