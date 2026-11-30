package com.learnings.observer.educative;

public class F16 implements IObserver{


    ISubject observable;

    public F16(ISubject observable){
        this.observable=observable;
        observable.addObserver(this);
    }

    public void fly() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println("F16 is flying...");
    }

    public void land(){
        System.out.println("F16 is landed");
        observable.removeObserver(this);
    }

    @Override
    public void update(Object newState) {

        System.out.println("taking actions according to new state...");

    }
}
