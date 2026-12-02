package com.learnings.builder.educative;

import com.learnings.visitor.educative.IAirCraft;

public abstract class AirCraftBuilder {

    public void buildEngine() {
    }

    public void buildWings() {
    }

    public void buildCockpit() {
    }

    public void buildBathRooms() {
    }

    abstract public IAirCraft getResult();

}
