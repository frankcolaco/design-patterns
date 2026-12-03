package com.learnings.singleton.example;

/**
 * Bill Pugh Implementation of Singleton
 *
 *  This implementation of singleton pattern takes advantage of Java memory model's guarantees about
 *  class initialization. Each class is initialized only once, when it is first used.
 *  if the class hasn't been used yet, it won't be loaded into memory and no memory will be
 *  associated for a static instance. this makes singleton implementation lazy-loaded and thread-safe;
 */
public final class BillPughImplementation {

    private BillPughImplementation(){
        if(InstanceHolder.instance !=null){
            throw new IllegalStateException("Already initialized...");
        }

    }

    /**
     * this static inner class holds singleton instance. it is not loaded into memory until
     * getInstance() is called.
     */
    private static class InstanceHolder{
        private static BillPughImplementation instance = new BillPughImplementation();
    }

    public static BillPughImplementation getInstance(){
        return InstanceHolder.instance;
    }

}
