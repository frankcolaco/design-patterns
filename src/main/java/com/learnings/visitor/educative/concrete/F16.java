package com.learnings.visitor.educative.concrete;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.visitor.IAirCraftVisitor;

public class F16 implements IAirCraft {

    @Override
    public void accept(IAirCraftVisitor visitor) {
        visitor.visitF16(this);
    }
}
