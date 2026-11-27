package com.learnings.visitor.gitref.visitor;

import com.learnings.visitor.gitref.concrete.Commander;
import com.learnings.visitor.gitref.concrete.Sergent;
import com.learnings.visitor.gitref.concrete.Soldier;

public interface UnitVisitor {

    void visit(Soldier soldier);
    void visit(Commander commander);
    void visit(Sergent sergent);
}
