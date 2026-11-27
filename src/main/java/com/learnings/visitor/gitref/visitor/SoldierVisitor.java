package com.learnings.visitor.gitref.visitor;

import com.learnings.visitor.gitref.concrete.Commander;
import com.learnings.visitor.gitref.concrete.Sergent;
import com.learnings.visitor.gitref.concrete.Soldier;

public class SoldierVisitor implements UnitVisitor{
    @Override
    public void visit(Soldier soldier) {
        System.out.println("Greetings "+soldier);
    }

    @Override
    public void visit(Commander commander) {

    }

    @Override
    public void visit(Sergent sergent) {

    }
}
