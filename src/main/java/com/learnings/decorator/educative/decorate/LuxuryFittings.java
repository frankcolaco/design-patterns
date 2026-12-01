package com.learnings.decorator.educative.decorate;

import com.learnings.decorator.educative.IAirCraft;

public class LuxuryFittings extends BoeingDecorator{

    private IAirCraft boeing;

    public LuxuryFittings(IAirCraft boeing){
        this.boeing=boeing;
    }

    @Override
    public void fly() {
        boeing.fly();
    }

    @Override
    public void land() {
        boeing.land();
    }

    @Override
    public float getWeight() {
        return (30.5f + boeing.getWeight());
    }
}
