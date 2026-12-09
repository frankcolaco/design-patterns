package com.learnings.abstract_factory.educative;

import com.learnings.abstract_factory.educative.factory.IAircraftFactory;
import com.learnings.abstract_factory.educative.parts.ICockpit;
import com.learnings.abstract_factory.educative.parts.IEngine;
import com.learnings.abstract_factory.educative.parts.IWings;

public class AirCraft {

    IEngine engine;
    ICockpit cockpit;
    IWings wings;
    IAircraftFactory aircraftFactory;
    String name;

    public AirCraft(IAircraftFactory aircraftFactory) {
        this.aircraftFactory = aircraftFactory;
    }

    protected AirCraft makeAircraft(){
         engine = aircraftFactory.createEngine();
         cockpit = aircraftFactory.createCockpit();
         wings = aircraftFactory.createWings();
         name = aircraftFactory.getAirCraftName();
         return this;
    }

    private void taxi(){
        System.out.println("Taxing on the runway...");
    }

    public void fly(){
        AirCraft airCraft = makeAircraft();
        airCraft.taxi();
        System.out.println(name+" is Flying....");
    }
}
