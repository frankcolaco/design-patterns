package com.learnings.abstract_factory.educative.factory;

import com.learnings.abstract_factory.educative.parts.ICockpit;
import com.learnings.abstract_factory.educative.parts.IEngine;
import com.learnings.abstract_factory.educative.parts.IWings;

public interface IAircraftFactory {

    IEngine createEngine();
    IWings createWings();
    ICockpit createCockpit();
    String getAirCraftName();
}
