package com.learnings.visitor.educative.visitor;


import com.learnings.visitor.educative.concrete.Boeing747;
import com.learnings.visitor.educative.concrete.CobraGunship;
import com.learnings.visitor.educative.concrete.F16;

public interface IAirCraftVisitor {

    void visitF16(F16 f16);

    void visitBoeing747(Boeing747 boeing747);

    void visitCobraGunship(CobraGunship cobraGunship);
}
