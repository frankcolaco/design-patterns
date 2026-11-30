package com.learnings.observer.example.subjects;

import com.learnings.observer.example.observers.Observer;

import java.util.ArrayList;
import java.util.List;

public class StockGrabber implements Subject {

    private List<Observer> observers;

    private double ibmPrice;
    private double applePrice;
    private double googlePrice;

    public StockGrabber() {
        observers = new ArrayList<>();
    }

    @Override
    public void register(Observer observer) {

        observers.add(observer);

    }

    @Override
    public void unregister(Observer observer) {

        int observerIdx = observers.indexOf(observer);
        System.out.println("Observer " + (observerIdx + 1) + " deleted");
        observers.remove(observerIdx);
    }

    @Override
    public void notifyObservers() {

        for (var observer : observers) {
            observer.update(ibmPrice, applePrice, googlePrice);
        }
    }

    public void setIbmPrice(double price) {
        this.ibmPrice = price;
        notifyObservers();
    }

    public void setApplePrice(double price) {
        this.applePrice = price;
        notifyObservers();
    }

    public void setGooglePrice(double price) {
        this.googlePrice = price;
        notifyObservers();
    }
}
