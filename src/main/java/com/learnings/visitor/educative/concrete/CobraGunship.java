package com.learnings.visitor.educative.concrete;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.visitor.IAirCraftVisitor;

public class CobraGunship implements IAirCraft {
    @Override
    public void accept(IAirCraftVisitor visitor) {
        visitor.visitCobraGunship(this);
    }
}
