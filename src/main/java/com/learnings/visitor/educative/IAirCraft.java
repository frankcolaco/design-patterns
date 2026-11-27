package com.learnings.visitor.educative;

import com.learnings.visitor.educative.visitor.IAirCraftVisitor;

public interface IAirCraft {

    // each concrete class is expected to define accept method
    void accept(IAirCraftVisitor visitor);
}
