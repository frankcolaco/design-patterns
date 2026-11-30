package com.learnings.observer.gitref.subjects;

import com.learnings.observer.gitref.WeatherType;

public interface WeatherObserver {

    void update(WeatherType currentWeather);
}
