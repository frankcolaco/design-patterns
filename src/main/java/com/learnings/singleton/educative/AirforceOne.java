package com.learnings.singleton.educative;

/**
 * in order to make this class thread safe we can go with one of the approaches
 * 1. make getInstance() synchronized
 * 2. initialize the static object new-up where it is declared.
 * <p>
 * Both approaches has problems
 * 1. synchronization is expensive
 * 2. static initialization creates object even if it's not required.
 * <p>
 * Both above approaches can be avoided by using double-checked locking
 */
public class AirforceOne {

    private static AirforceOne airforceOne;

    private AirforceOne() {
    }

    public void fly() {
        System.out.println("Airforce one is flying....");
    }

    public static AirforceOne getInstance() {
        if (airforceOne == null) {
            airforceOne = new AirforceOne();
        }
        return airforceOne;
    }
}
