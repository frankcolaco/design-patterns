package com.learnings.visitor.educative;

import com.learnings.visitor.educative.concrete.AirForce;
import com.learnings.visitor.educative.visitor.MetricsVisitor;

import java.util.Iterator;

public class Client {

    public void main(AirForce airForce){
        Iterator<IAirCraft> planes = airForce.getIterator();
        MetricsVisitor metricsVisitor = new MetricsVisitor();

        while(planes.hasNext()){
            planes.next().accept(metricsVisitor);
        }
        metricsVisitor.printMetricsResults();
    }
}
