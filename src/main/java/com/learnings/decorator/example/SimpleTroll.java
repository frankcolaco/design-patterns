package com.learnings.decorator.example;

public class SimpleTroll implements Troll {
    @Override
    public void attack() {
        System.out.println("The Troll tries to grab you...");
    }

    @Override
    public int getAttackPower() {
        return 10;
    }

    @Override
    public void fleeBattle() {
        System.out.println("The Troll Shrieks in horror and runs away!");
    }
}
