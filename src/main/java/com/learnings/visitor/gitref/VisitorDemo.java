package com.learnings.visitor.gitref;

import com.learnings.visitor.gitref.concrete.Commander;
import com.learnings.visitor.gitref.concrete.Sergent;
import com.learnings.visitor.gitref.concrete.Soldier;
import com.learnings.visitor.gitref.visitor.CommanderVisitor;
import com.learnings.visitor.gitref.visitor.SergentVisitor;
import com.learnings.visitor.gitref.visitor.SoldierVisitor;

public class VisitorDemo {

    public static void main(String[] args) {
        var commander = new Commander(
                new Sergent(new Soldier(), new Soldier(), new Soldier()),
                new Sergent(new Soldier(), new Soldier(), new Soldier())
        );

        commander.accept(new SoldierVisitor());
        commander.accept(new SergentVisitor());
        commander.accept(new CommanderVisitor());
    }
}
