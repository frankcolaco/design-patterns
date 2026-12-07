package com.learnings.prototype.example;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@RequiredArgsConstructor
public class ElfMage extends Mage{

    private final String helpType;

    public ElfMage(ElfMage source){
        super(source);
        this.helpType = source.helpType;
    }

    @Override
    public String toString() {
        return "Elven Mage helps in " + helpType ;
    }
}
