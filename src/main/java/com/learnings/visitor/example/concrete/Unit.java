package com.learnings.visitor.example.concrete;

import com.learnings.visitor.example.visitor.UnitVisitor;

import java.util.Arrays;

/**
 * Consider a tree structure with army units.
 * Commander has two sergeants under it and each sergeant has three soldiers under them.
 * Given that the hierarchy implements the visitor pattern,
 * we can easily create new objects that interact with the commander, sergeants, soldiers, or all of them.
 *
 * Given the army unit example from above, we first have the Unit and UnitVisitor base types.
 */

public abstract class Unit {

    private final Unit[] children;

    public Unit(Unit[] children) {
        this.children = children;
    }

    public void accept(UnitVisitor unitVisitor){
        Arrays.stream(children).forEach(child -> child.accept(unitVisitor));
    }
}
