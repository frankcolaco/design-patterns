package com.learnings.builder.example;

import java.util.Locale;

public enum Profession {

    WARRIOR,
    THIEF,
    MAGE,
    PRIEST;

    @Override
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
