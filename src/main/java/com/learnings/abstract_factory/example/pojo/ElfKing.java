package com.learnings.abstract_factory.example.pojo;

public class ElfKing implements King{

    private static final String DESCRIPTION = "This is Elven King";

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }
}
