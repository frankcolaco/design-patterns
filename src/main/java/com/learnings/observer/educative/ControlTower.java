package com.learnings.observer.educative;

import java.util.ArrayList;
import java.util.List;

public class ControlTower implements ISubject{

    List<IObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(IObserver iObserver) {
        observers.add(iObserver);
    }

    @Override
    public void removeObserver(IObserver iObserver) {

    }

    @Override
    public void notifyObserver() {

        for(IObserver iObserver1:observers){
            // We are passing null for state here but we
            // could pass 'this' the subject itself or a
            // type representing the state. These two options
            // represent the Pull vs Push models
            iObserver1.update(null);
        }

    }

    /**
     * This is hypothetical function that runs perptually, gathering
     * runway and weather conditions and notifying all observers of
     * them periodically.
     */
    public void run(){
        for(int i=0;i<1000;i++){
            // get new runway/weather conditions and update observers
            // every five minutes
            // Thread.sleep(1000 * 60 * 5)
            notifyObserver();
        }
    }
}
