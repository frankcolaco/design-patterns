package com.learnings.singleton;

import com.learnings.singleton.educative.AirforceOne;
import com.learnings.singleton.educative.AirforceOneDoubleCheckedLocking;
import com.learnings.singleton.example.*;

public class SingletonDemo {

    public static void main(String[] args) {
        AirforceOne airforceOne = AirforceOne.getInstance();
        airforceOne.fly();

        System.out.println("--- running double checked locking example ---");

        AirforceOneDoubleCheckedLocking airforceOneDoubleCheckedLocking = AirforceOneDoubleCheckedLocking.getInstance();
        airforceOneDoubleCheckedLocking.fly();

        System.out.println("--- enum singleton example ---");

        var eIvoryTower1 = EnumIvoryTower.INSTANCE;
        var eIvoryTower2 = EnumIvoryTower.INSTANCE;

        System.out.println("enum1:: " + eIvoryTower1.hashCode());
        System.out.println("enum2:: " + eIvoryTower2.hashCode());

        System.out.println("--- running simple singleton ---");
        IvoryTower ivoryTower = IvoryTower.getInstance();
        System.out.println("ivoryTower:: " + ivoryTower.hashCode());

        System.out.println("--- running ondemand initializing singleton ---");
        InitializingOnDemandHolderIdiom idiom = InitializingOnDemandHolderIdiom.getInstance();
        System.out.println("idiom:: "+idiom.hashCode());

        System.out.println("--- running threadsafe singleton ---");
        ThreadSafeLazyLoadingIvoryTower tower = ThreadSafeLazyLoadingIvoryTower.getInstance();
        System.out.println("thread safe tower:: "+tower.hashCode());

        System.out.println("--- ThreadSafe with double checked locking ---");
        ThreadSafeDoubleCheckedLocking multiThreadedSingleton = ThreadSafeDoubleCheckedLocking.getInstance();
        System.out.println("multiThreadedSingleton:: "+multiThreadedSingleton.hashCode());

        System.out.println("--- running bill pugh implementation ...");
        BillPughImplementation billPughImplementation = BillPughImplementation.getInstance();
        System.out.println("billPughImplementation:: "+billPughImplementation.hashCode());
    }
}
