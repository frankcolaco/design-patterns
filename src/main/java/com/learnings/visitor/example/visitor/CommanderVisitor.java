package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Commander;
import com.learnings.visitor.example.concrete.Sergent;
import com.learnings.visitor.example.concrete.Soldier;

public class CommanderVisitor implements UnitVisitor {

    @Override
    public void visit(Soldier soldier) {

    }

    @Override
    public void visit(Commander commander) {
        System.out.println("Good to see you "+commander);
    }

    @Override
    public void visit(Sergent sergent) {

    }
}
