package com.learnings.observer.example.observers;

import com.learnings.observer.example.WeatherType;
import com.learnings.observer.example.subjects.WeatherObserver;

public class Hobbits implements WeatherObserver {
    @Override
    public void update(WeatherType currentWeather) {
        System.out.println("Hobbits are facing " + currentWeather.getDescription() + " weather now...");
    }
}
