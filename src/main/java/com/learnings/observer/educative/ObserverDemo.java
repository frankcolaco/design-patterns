package com.learnings.observer.educative;

public class ObserverDemo {

    public static void main(String[] args) throws InterruptedException {

        ControlTower ATC = new ControlTower();
        F16 flight16 = new F16(ATC);


        flight16.fly();

        ATC.run();
        flight16.land();

    }
}
