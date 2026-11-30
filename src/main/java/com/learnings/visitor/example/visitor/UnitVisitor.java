package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Commander;
import com.learnings.visitor.example.concrete.Sergent;
import com.learnings.visitor.example.concrete.Soldier;

public interface UnitVisitor {

    void visit(Soldier soldier);
    void visit(Commander commander);
    void visit(Sergent sergent);
}
