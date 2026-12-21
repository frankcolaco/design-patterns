package com.learnings.bridge.educative;

public abstract class AbstractCorolla {

    protected AbstractCorollaImpl abstractCorolla;

    public AbstractCorolla(AbstractCorollaImpl abstractCorolla) {
        this.abstractCorolla = abstractCorolla;
    }

    public abstract void listSafetyEquipment();

    public abstract boolean isCarRightHanded();

    public void setCorollaImpl(AbstractCorollaImpl corollaImpl) {
        this.abstractCorolla = corollaImpl;
    }
}
