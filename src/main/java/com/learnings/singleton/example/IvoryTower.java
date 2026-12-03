package com.learnings.singleton.example;

public final class IvoryTower {

    private IvoryTower(){
        if(INSTANCE != null){
            throw new IllegalStateException("Already initialized");
        }
    }

    private static final IvoryTower INSTANCE = new IvoryTower();

    public static IvoryTower getInstance(){
        return INSTANCE;
    }
}
