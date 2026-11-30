package com.learnings.visitor.gitref.concrete;

import com.learnings.visitor.gitref.visitor.Visitable;
import lombok.Getter;

@Getter
public class Tobacco implements Visitor{

    private double price;

    public Tobacco(double price){
        this.price=price;
    }

    @Override
    public double accept(Visitable visitor) {
        return visitor.calculateTax(this);
    }
}
