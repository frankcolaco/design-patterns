package com.learnings.abstract_factory.educative.factory;

import com.learnings.abstract_factory.educative.parts.*;

public class Boeing747Factory implements IAircraftFactory {
    @Override
    public IEngine createEngine() {
        return new BoeingEngine();
    }

    @Override
    public IWings createWings() {
        return new BoeingWings();
    }

    @Override
    public ICockpit createCockpit() {
        return new BoeingCockpit();
    }

    @Override
    public String getAirCraftName() {
        return "Boeing";
    }
}
