package com.learnings.iterator.educative;

import com.learnings.visitor.educative.IAirCraft;

import java.util.List;

public class JetsIterator implements Iterator {

    List<IAirCraft> jets;
    int jetsPosition = 0;

    public JetsIterator(List<IAirCraft> aircrafts) {
        this.jets = aircrafts;
    }

    @Override
    public IAirCraft next() {

        if(jetsPosition <jets.size()){
            return jets.get(jetsPosition++);
        }
        throw new RuntimeException("No more elements");
    }

    @Override
    public boolean hasNext() {
        return false;
    }
}
