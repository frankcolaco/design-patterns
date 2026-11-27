package com.learnings.visitor.educative.concrete;

import com.learnings.visitor.educative.IAirCraft;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * Visitor pattern defines operations to be performed on nodes of various data structures,
 * enhancing Java application extensibility.
 */

public class AirForce {

    private Collection<IAirCraft> planes = new ArrayList<>();

    public Iterator<IAirCraft> getIterator(){
        return planes.iterator();
    }
}
