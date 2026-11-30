package com.learnings.observer.example.subjects;

import com.learnings.observer.example.observers.Observer;

public interface Subject {

    void register(Observer observer);
    void unregister(Observer observer);
    void notifyObservers();
}
