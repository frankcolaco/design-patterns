package com.learnings.visitor.example.concrete;

import com.learnings.visitor.example.visitor.Visitable;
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
