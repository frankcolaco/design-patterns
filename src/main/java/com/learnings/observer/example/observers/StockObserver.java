package com.learnings.observer.example.observers;

import com.learnings.observer.example.subjects.StockGrabber;

public class StockObserver implements Observer {

    private double ibmPrice;
    private double googlePrice;
    private double applePrice;

    private static int observerIdTracker = 0;

    private int observerId;

    private StockGrabber stockGrabber;

    public StockObserver(StockGrabber grabber) {
        this.stockGrabber = grabber;
        this.observerId = ++observerIdTracker;
        System.out.println("New observer: " + this.observerId);

        stockGrabber.register(this);
    }

    @Override
    public void update(double ibmPrice, double applPrice, double google) {
        this.applePrice = applPrice;
        this.ibmPrice = ibmPrice;
        this.googlePrice = google;

        printPrices();
    }

    private void printPrices(){
        System.out.println(observerId + "\nIBM: "+ibmPrice +
                "\nApple: "+applePrice+
                "\nGoogle: "+googlePrice);
    }
}
