package com.learnings.iterator.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public class Item {

    @Getter
    @Setter
    private ItemType itemType;

    private final String name;

    @Override
    public String toString() {
        return name;
    }
}

