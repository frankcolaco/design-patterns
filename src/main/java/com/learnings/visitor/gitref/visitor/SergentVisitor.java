package com.learnings.visitor.gitref.visitor;

import com.learnings.visitor.gitref.concrete.Commander;
import com.learnings.visitor.gitref.concrete.Sergent;
import com.learnings.visitor.gitref.concrete.Soldier;

public class SergentVisitor implements UnitVisitor{
    @Override
    public void visit(Soldier soldier) {

    }

    @Override
    public void visit(Commander commander) {

    }

    @Override
    public void visit(Sergent sergent) {
        System.out.println("Hello "+sergent);
    }
}
