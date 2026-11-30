package com.learnings.observer;

import com.learnings.observer.example.observers.Hobbits;
import com.learnings.observer.example.observers.Orcs;
import com.learnings.observer.example.observers.StockObserver;
import com.learnings.observer.example.subjects.StockGrabber;
import com.learnings.observer.example.subjects.Weather;

public class ObserverDemo {

    public static void main(String[] args) {
        var weather = new Weather();
        weather.addObservers(new Orcs());
        weather.addObservers(new Hobbits());

        weather.timePasses();
        weather.timePasses();
        weather.timePasses();
        weather.timePasses();

        System.out.println("--- Running Stocks example ---");

        StockGrabber stockGrabber = new StockGrabber();

        StockObserver observer = new StockObserver(stockGrabber);
        stockGrabber.setApplePrice(245);
        stockGrabber.setGooglePrice(325);
        stockGrabber.setIbmPrice(245);

        StockObserver observer1 = new StockObserver(stockGrabber);
        stockGrabber.setIbmPrice(245.55);
        stockGrabber.setGooglePrice(325.25);
        stockGrabber.setApplePrice(245.05);

        stockGrabber.unregister(observer);

        stockGrabber.setIbmPrice(245.50);
        stockGrabber.setGooglePrice(325.20);
        stockGrabber.setApplePrice(245.15);

    }
}
