package com.learnings.singleton.example;

public final class ThreadSafeLazyLoadingIvoryTower {

    private static volatile ThreadSafeLazyLoadingIvoryTower threadSafeLazyLoadingIvoryTower;

    private ThreadSafeLazyLoadingIvoryTower(){
        if(threadSafeLazyLoadingIvoryTower !=null){
            throw new IllegalStateException("Already initialized...");
        }
    }

    public static synchronized ThreadSafeLazyLoadingIvoryTower getInstance(){
        if(threadSafeLazyLoadingIvoryTower == null){
            threadSafeLazyLoadingIvoryTower = new ThreadSafeLazyLoadingIvoryTower();
        }
        return threadSafeLazyLoadingIvoryTower;
    }
}
