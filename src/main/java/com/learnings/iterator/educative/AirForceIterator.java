package com.learnings.iterator.educative;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.concrete.Boeing747;

import java.util.LinkedList;
import java.util.List;

public class AirForceIterator implements Iterator {

    List<IAirCraft> jets;
    IAirCraft[] helis;
    LinkedList<Boeing747> cargo;
    int jetsPosition = 0;
    int helisPosition = 0;
    int cargoPosition = 0;

    public AirForceIterator(AirForce airForce) {
        jets = airForce.getJets();
        helis = airForce.getHelis();
        cargo = airForce.getCargo();
    }

    @Override
    public IAirCraft next() {

        if (helisPosition < helis.length) {
            return helis[helisPosition++];
        }

        if (jetsPosition < jets.size()) {
            return jets.get(jetsPosition++);
        }

        if (cargoPosition < cargo.size()) {
            return cargo.get(cargoPosition++);
        }

        throw new RuntimeException("no more elements");

    }

    @Override
    public boolean hasNext() {
        return helis.length > helisPosition ||
                jets.size() > jetsPosition ||
                cargo.size() >cargoPosition;
    }
}
