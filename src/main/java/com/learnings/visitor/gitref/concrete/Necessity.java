package com.learnings.visitor.gitref.concrete;

import com.learnings.visitor.gitref.visitor.Visitable;
import lombok.Getter;

@Getter
public class Necessity implements Visitor{

    private double price;

    public Necessity(double price){
        this.price=price;
    }

    @Override
    public double accept(Visitable visitor) {
        return visitor.calculateTax(this);
    }
}
