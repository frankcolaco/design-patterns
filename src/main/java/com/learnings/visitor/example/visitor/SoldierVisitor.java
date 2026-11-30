package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Commander;
import com.learnings.visitor.example.concrete.Sergent;
import com.learnings.visitor.example.concrete.Soldier;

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
