package com.learnings.decorator.example;

public class ClubbedTroll implements Troll{

    private final Troll decorated;

    public ClubbedTroll(Troll troll){
        this.decorated = troll;
    }

    @Override
    public void attack() {
        decorated.attack();
    }

    @Override
    public int getAttackPower() {
        return decorated.getAttackPower()+10;
    }

    @Override
    public void fleeBattle() {
        decorated.fleeBattle();
    }
}
