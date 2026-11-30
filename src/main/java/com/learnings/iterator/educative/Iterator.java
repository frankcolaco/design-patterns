package com.learnings.iterator.educative;

import com.learnings.visitor.educative.IAirCraft;

public interface Iterator {

    IAirCraft next();
    boolean hasNext();
}
