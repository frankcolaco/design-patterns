package com.learnings.observer.educative;

/**
 * this class/interface is responsible for creating new updates
 */
public interface ISubject {

    void addObserver(IObserver iObserver);
    void removeObserver(IObserver iObserver);
    void notifyObserver();
}
