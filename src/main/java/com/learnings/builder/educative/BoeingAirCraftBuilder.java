package com.learnings.builder.educative;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.concrete.Boeing747;

public class BoeingAirCraftBuilder extends AirCraftBuilder {

    private Boeing747 boeing747;

    @Override
    public void buildEngine() {
        System.out.println("building engine of boeing");
    }

    @Override
    public void buildWings() {
        System.out.println("building wings of boeing");
    }

    @Override
    public void buildCockpit() {
        System.out.println("cockpit building in progress");
    }

    @Override
    public void buildBathRooms() {
        System.out.println("building bath rooms for boeing");
    }

    @Override
    public IAirCraft getResult() {
        return boeing747;
    }
}
