package com.learnings.observer;

import com.learnings.observer.gitref.observers.Hobbits;
import com.learnings.observer.gitref.observers.Orcs;
import com.learnings.observer.gitref.subjects.Weather;

public class ObserverDemo {

    public static void main(String[] args) {
        var weather = new Weather();
        weather.addObservers(new Orcs());
        weather.addObservers(new Hobbits());

        weather.timePasses();
        weather.timePasses();
        weather.timePasses();
        weather.timePasses();

    }
}
