package com.learnings.abstract_factory.educative.factory;

import com.learnings.abstract_factory.educative.parts.*;

public class F16Factory implements IAircraftFactory {
    @Override
    public IEngine createEngine() {
        return new F16Engine();
    }

    @Override
    public IWings createWings() {
        return new F16Wings();
    }

    @Override
    public ICockpit createCockpit() {
        return new F16Cockpit();
    }

    @Override
    public String getAirCraftName() {
        return "F16";
    }


}
