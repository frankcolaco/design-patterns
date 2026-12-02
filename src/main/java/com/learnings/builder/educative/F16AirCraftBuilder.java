package com.learnings.builder.educative;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.concrete.F16;

public class F16AirCraftBuilder extends AirCraftBuilder {

    private F16 f16;

    @Override
    public void buildEngine() {
        // get F-16 an engine
        // f16.engine = new F16Engine();
        System.out.println("building engine of F16");
    }

    @Override
    public void buildWings() {
        // get F-16 wings
        // f16.wings = new F16Wings();
        System.out.println("building wings of F16");
    }

    @Override
    public void buildCockpit() {
        // get F-16 a cockpit
        // f16.cockpit = new F16Cockpit();
        f16 = new F16();
        System.out.println("building cockpit of F16");
    }

    @Override
    public IAirCraft getResult() {
        return f16;
    }
}
