package com.learnings.observer.example.observers;

import com.learnings.observer.example.WeatherType;

public interface WeatherObserver {

    void update(WeatherType currentWeather);
}
