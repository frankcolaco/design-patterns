package com.learnings.visitor.example;

import com.learnings.visitor.example.concrete.*;
import com.learnings.visitor.example.visitor.CommanderVisitor;
import com.learnings.visitor.example.visitor.SergentVisitor;
import com.learnings.visitor.example.visitor.SoldierVisitor;
import com.learnings.visitor.example.visitor.TaxVisitor;

public class VisitorDemo {

    public static void main(String[] args) {
        var commander = new Commander(
                new Sergent(new Soldier(), new Soldier(), new Soldier()),
                new Sergent(new Soldier(), new Soldier(), new Soldier())
        );

        commander.accept(new SoldierVisitor());
        commander.accept(new SergentVisitor());
        commander.accept(new CommanderVisitor());

        System.out.println("---- Running Another example with Visitor ----");

        TaxVisitor taxVisitor = new TaxVisitor();
        Necessity necessity = new Necessity(98.5);
        Liquor liquor = new Liquor(1500);
        Tobacco tobacco = new Tobacco(150);

        System.out.println(necessity.accept(taxVisitor));
        System.out.println(liquor.accept(taxVisitor));
        System.out.println(tobacco.accept(taxVisitor));
    }
}
