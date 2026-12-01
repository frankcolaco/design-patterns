package com.learnings.decorator.educative;

public class Boeing747 implements IAirCraft {
    @Override
    public void fly() {
        System.out.println("Boeing is flying...");
    }

    @Override
    public void land() {
        System.out.println("Boeing is landing...");
    }

    @Override
    public float getWeight() {
        return baseWeight;
    }
}
