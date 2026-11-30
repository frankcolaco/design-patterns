package com.learnings.visitor.example.concrete;

import com.learnings.visitor.example.visitor.UnitVisitor;

public class Commander extends Unit {
    public Commander(Unit... children) {
        super(children);
    }

    @Override
    public void accept(UnitVisitor unitVisitor) {
        unitVisitor.visit(this);
        super.accept(unitVisitor);
    }

    @Override
    public String toString() {
        return "Commander";
    }
}
