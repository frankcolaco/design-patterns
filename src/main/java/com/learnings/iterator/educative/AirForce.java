package com.learnings.iterator.educative;

import com.learnings.visitor.educative.IAirCraft;
import com.learnings.visitor.educative.concrete.Boeing747;
import com.learnings.visitor.educative.concrete.CobraGunship;
import com.learnings.visitor.educative.concrete.F16;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class AirForce {

    List<IAirCraft> jets = new ArrayList<>();
    IAirCraft[] helis = new IAirCraft[1];
    LinkedList<Boeing747> cargo = new LinkedList<>();

    public List<IAirCraft> getJets() {
        return jets;
    }

    public IAirCraft[] getHelis() {
        return helis;
    }

    public LinkedList<Boeing747> getCargo() {
        return cargo;
    }

    public AirForce() {
        jets.add(new F16());
        helis[0] = new CobraGunship();
        cargo.add(new Boeing747());
    }

    // this method returns a different concrete iterator that traverses over entire airforce planes
    public Iterator createIterator() {
        return new AirForceIterator(this);
    }

    // this method returns a different concrete iterator that traverses over jets only
    public Iterator createJetsIterator() {
        return new JetsIterator(jets);
    }
}
