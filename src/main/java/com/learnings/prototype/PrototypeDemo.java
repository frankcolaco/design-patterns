package com.learnings.prototype;

import com.learnings.prototype.educative.F16;
import com.learnings.prototype.educative.F16AEngine;
import com.learnings.prototype.educative.IAircraftPrototype;
import com.learnings.prototype.example.*;

public class PrototypeDemo {

    public static void main(String[] args) {

        IAircraftPrototype prototype = new F16();

        IAircraftPrototype f16A = prototype.clone();
        f16A.setEngine(new F16AEngine());

        f16A.fly();

        System.out.println("--- Running Example demo ---");

        var factory = new HeroFactoryImpl(
                new ElfMage("cooking"),
                new ElfBeast("protecting"),
                new ElfWarlord("cleaning"));

        var mage = factory.createMage();
        var warlord = factory.createWarlord();
        var beast = factory.createBeast();

        System.out.println(mage.toString());
        System.out.println(warlord.toString());
        System.out.println(beast.toString());

        factory = new HeroFactoryImpl(
                new OrcMage("axe"),
                new OrcBeast("sword"),
                new OrcWarlord("laser")
        );

        mage = factory.createMage();
        warlord = factory.createWarlord();
        beast = factory.createBeast();

        System.out.println(mage);
        System.out.println(warlord);
        System.out.println(beast);
    }
}
