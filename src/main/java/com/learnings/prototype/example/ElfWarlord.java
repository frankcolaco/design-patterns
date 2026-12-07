package com.learnings.prototype.example;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@RequiredArgsConstructor
public class ElfWarlord extends Warlord {

    private final String helpType;

    public ElfWarlord(ElfWarlord source) {
        super(source);
        this.helpType = source.helpType;
    }

    @Override
    public String toString() {
        return "Elven Mage helps in " + helpType;
    }
}
