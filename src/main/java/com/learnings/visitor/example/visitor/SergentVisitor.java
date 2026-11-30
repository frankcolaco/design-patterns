package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Commander;
import com.learnings.visitor.example.concrete.Sergent;
import com.learnings.visitor.example.concrete.Soldier;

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
