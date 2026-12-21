package com.learnings.bridge.educative;

public class Corolla_L_Impl_NorthAmerica extends AbstractCorollaImpl{
    @Override
    public void listSafetyEquipment() {
        System.out.println("High safety standards");
    }

    @Override
    public boolean isCarRightHanded() {
        return true;
    }
}
