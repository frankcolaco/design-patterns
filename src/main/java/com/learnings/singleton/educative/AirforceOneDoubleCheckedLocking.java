package com.learnings.singleton.educative;

public class AirforceOneDoubleCheckedLocking {

    private volatile static AirforceOneDoubleCheckedLocking oneDoubleCheckedLocking;

    private AirforceOneDoubleCheckedLocking() {
    }

    public void fly() {
        System.out.println("AirforceOne is flying high...");
    }

    public static AirforceOneDoubleCheckedLocking getInstance() {

        if (oneDoubleCheckedLocking == null) {
            synchronized (AirforceOneDoubleCheckedLocking.class) {
                if (oneDoubleCheckedLocking == null) {
                    oneDoubleCheckedLocking = new AirforceOneDoubleCheckedLocking();
                }
            }
        }
        return oneDoubleCheckedLocking;
    }
}
