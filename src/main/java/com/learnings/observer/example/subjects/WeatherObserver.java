package com.learnings.observer.example.subjects;

import com.learnings.observer.example.WeatherType;

public interface WeatherObserver {

    void update(WeatherType currentWeather);
}
