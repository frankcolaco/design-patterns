package com.learnings.visitor.gitref.concrete;

import com.learnings.visitor.gitref.visitor.Visitable;
import lombok.Getter;

@Getter
public class Liquor implements Visitor {

    private double price;

    public Liquor(double price){
        this.price=price;
    }

    @Override
    public double accept(Visitable visitable) {
        return visitable.calculateTax(this);
    }
}
