package com.learnings.abstract_factory;

import com.learnings.abstract_factory.educative.AirCraft;
import com.learnings.abstract_factory.educative.factory.Boeing747Factory;
import com.learnings.abstract_factory.educative.factory.F16Factory;
import com.learnings.abstract_factory.example.factory.KingdomFactory;
import com.learnings.abstract_factory.example.pojo.Kingdom;

public class AbstractFactoryDemo {

    public static void main(String[] args) {

        F16Factory f16Factory = new F16Factory();
        Boeing747Factory boeing747Factory = new Boeing747Factory();

        AirCraft f16 = new AirCraft(f16Factory);
        AirCraft boeing747 = new AirCraft(boeing747Factory);

        f16.fly();
        boeing747.fly();

        System.out.println("--- running orc and elf example ---");
        Kingdom kingdom = new Kingdom();
        KingdomFactory kingdomFactory = Kingdom.FactoryMaker.makeFactory(Kingdom.FactoryMaker.KingdomType.ELF);
        kingdom.setArmy(kingdomFactory.createArmy());
        kingdom.setCastle(kingdomFactory.createCastle());
        kingdom.setKing(kingdomFactory.createKing());

        System.out.println(kingdom.getArmy().getDescription());
        System.out.println(kingdom.getCastle().getDescription());
        System.out.println(kingdom.getKing().getDescription());

    }
}
