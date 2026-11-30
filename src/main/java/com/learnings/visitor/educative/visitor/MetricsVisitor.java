package com.learnings.visitor.educative.visitor;


import com.learnings.visitor.educative.concrete.Boeing747;
import com.learnings.visitor.educative.concrete.CobraGunship;
import com.learnings.visitor.educative.concrete.F16;

public class MetricsVisitor implements IAirCraftVisitor {
    @Override
    public void visitF16(F16 f16) {
        // logic for calculating Metrics of F16
    }

    @Override
    public void visitBoeing747(Boeing747 boeing747) {
        // logic for calculating Metrics for Boeing
    }

    @Override
    public void visitCobraGunship(CobraGunship cobraGunship) {

    }

    public void printMetricsResults(){}
}
