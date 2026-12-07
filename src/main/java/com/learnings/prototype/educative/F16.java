package com.learnings.prototype.educative;

public class F16 implements IAircraftPrototype {

    F16Engine engine = new F16Engine();

    @Override
    public void fly() {
        System.out.println("F16 is flying...");
    }

    @Override
    public IAircraftPrototype clone() {
        return new F16();
    }

    @Override
    public void setEngine(F16Engine engine) {
        this.engine = engine;
    }
}
