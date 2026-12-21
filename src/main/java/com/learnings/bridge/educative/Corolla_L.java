package com.learnings.bridge.educative;

public class Corolla_L extends AbstractCorolla{


    public Corolla_L(AbstractCorollaImpl abstractCorolla){
        super(abstractCorolla);
    }

    @Override
    public void listSafetyEquipment() {
        abstractCorolla.listSafetyEquipment();
    }

    @Override
   public boolean isCarRightHanded() {
        return abstractCorolla.isCarRightHanded();
    }
}
