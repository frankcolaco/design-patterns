package com.learnings.singleton.example;

public final class ThreadSafeDoubleCheckedLocking {

    private static volatile ThreadSafeDoubleCheckedLocking instance;

    private ThreadSafeDoubleCheckedLocking() {
        if (instance != null) {
            throw new IllegalStateException("Already initialized...");
        }
    }

    // this method implementation is as per Joshua Bloch " Effective Java, Second Edition"
    // having a local variable increases performance by 25%.
    public static ThreadSafeDoubleCheckedLocking getInstance() {

        var result = instance;

        if (result == null) {
            synchronized (ThreadSafeDoubleCheckedLocking.class) {
                result = instance;
                if (result == null) {
                    result = new ThreadSafeDoubleCheckedLocking();
                    instance = result;
                }
            }
        }
        return result;
    }
}
