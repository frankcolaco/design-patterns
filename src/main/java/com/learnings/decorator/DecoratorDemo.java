package com.learnings.decorator;

import com.learnings.decorator.educative.Boeing747;
import com.learnings.decorator.educative.IAirCraft;
import com.learnings.decorator.educative.decorate.BulletProof;
import com.learnings.decorator.educative.decorate.LuxuryFittings;
import com.learnings.decorator.example.ClubbedTroll;
import com.learnings.decorator.example.SimpleTroll;
import com.learnings.decorator.example.Troll;

public class DecoratorDemo {

    public static void main(String[] args) {
        IAirCraft simpleBoeing = new Boeing747();
        IAirCraft luxuryBoeing = new LuxuryFittings(simpleBoeing);
        IAirCraft bulletProofBoeing = new BulletProof(luxuryBoeing);
        float netWeight = bulletProofBoeing.getWeight();
        System.out.println("Final weight of a luxury bullet proof boeing is : "+netWeight);
        System.out.println();
        System.out.println("--- Running Troll Example ---");

        Troll simpleTroll = new SimpleTroll();
        simpleTroll.attack();
        simpleTroll.fleeBattle();
        System.out.println("Simple troll power: "+simpleTroll.getAttackPower());

        System.out.println();
        System.out.println("A troll with club surprises you");
        var clubbedTroll = new ClubbedTroll(simpleTroll);
        clubbedTroll.attack();
        clubbedTroll.fleeBattle();
        System.out.println("Clubbed troll power: "+clubbedTroll.getAttackPower());
    }
}
