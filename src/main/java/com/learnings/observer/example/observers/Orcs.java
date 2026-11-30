package com.learnings.observer.example.observers;

import com.learnings.observer.example.WeatherType;
import com.learnings.observer.example.subjects.WeatherObserver;

public class Orcs implements WeatherObserver {
    @Override
    public void update(WeatherType currentWeather) {
        System.out.println("Orcs are facing " + currentWeather.getDescription() + " weather now...");

    }
}
