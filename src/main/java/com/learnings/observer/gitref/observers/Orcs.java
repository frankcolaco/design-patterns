package com.learnings.observer.gitref.observers;

import com.learnings.observer.gitref.WeatherType;
import com.learnings.observer.gitref.subjects.WeatherObserver;

public class Orcs implements WeatherObserver {
    @Override
    public void update(WeatherType currentWeather) {
        System.out.println("Orcs are facing " + currentWeather.getDescription() + " weather now...");

    }
}
