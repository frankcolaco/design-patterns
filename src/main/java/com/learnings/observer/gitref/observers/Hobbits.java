package com.learnings.observer.gitref.observers;

import com.learnings.observer.gitref.WeatherType;
import com.learnings.observer.gitref.subjects.WeatherObserver;

public class Hobbits implements WeatherObserver {
    @Override
    public void update(WeatherType currentWeather) {
        System.out.println("Hobbits are facing " + currentWeather.getDescription() + " weather now...");
    }
}
