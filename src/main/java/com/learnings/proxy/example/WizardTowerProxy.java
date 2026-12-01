package com.learnings.proxy.example;

public class WizardTowerProxy implements WizardTower {

    private static final int NUM_WIZARDS_ALLOWED = 3;
    private int numWizards;
    private final WizardTower tower;

    public WizardTowerProxy(WizardTower wizardTower) {
        this.tower = wizardTower;
    }

    @Override
    public void enter(Wizard wizard) {

        if(numWizards < NUM_WIZARDS_ALLOWED){
            tower.enter(wizard);
            numWizards++;
        }else{
            System.out.println(wizard + " is not allowed to enter!");
        }
    }
}
