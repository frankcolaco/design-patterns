package com.learnings.observer.example.subjects;

import com.learnings.observer.example.WeatherType;
import com.learnings.observer.example.observers.WeatherObserver;

import java.util.ArrayList;
import java.util.List;

public class Weather {

    private WeatherType currentWeather;
    private final List<WeatherObserver> observers;

    public Weather() {
        currentWeather = WeatherType.SUNNY;
        observers = new ArrayList<>();
    }

    public void addObservers(WeatherObserver weatherObserver) {
        observers.add(weatherObserver);
    }

    public void removeObservers(WeatherObserver weatherObserver) {
        observers.remove(weatherObserver);
    }

    /**
     * make time pass for weather
     */
    public void timePasses() {
        var enumValues = WeatherType.values();
        currentWeather = enumValues[(currentWeather.ordinal() + 1) % enumValues.length];
        System.out.println("The weather changed: " + currentWeather);
        notifyObservers();
    }

    public void notifyObservers() {
        for (var obs : observers) {
            obs.update(currentWeather);
        }
    }
}
