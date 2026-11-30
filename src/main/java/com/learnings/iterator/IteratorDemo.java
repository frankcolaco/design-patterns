package com.learnings.iterator;

import com.learnings.iterator.educative.AirForce;
import com.learnings.iterator.educative.Iterator;
import com.learnings.iterator.example.ItemType;
import com.learnings.iterator.example.TreasureChest;

import static com.learnings.iterator.example.ItemType.*;

public class IteratorDemo {

    private static final TreasureChest TREASURE_CHEST = new TreasureChest();

    public static void main(String[] args) {
        AirForce airForce = new AirForce();

        Iterator jets = airForce.createJetsIterator();

        while(jets.hasNext()){
            System.out.println(jets.next());
        }

        Iterator allPlanes = airForce.createIterator();

        while(allPlanes.hasNext()){
            System.out.println(allPlanes.next());
        }

        System.out.println("--- running treasure chest iterator ---");

        demostrateTreasureChestForType(RING);
        demostrateTreasureChestForType(WEAPON);
        demostrateTreasureChestForType(POTION);
        demostrateTreasureChestForType(ANY);
    }

    private static void demostrateTreasureChestForType(ItemType itemType) {

        System.out.println("item iterator for itemType: "+itemType+ " : ");
        var itemIterator = TREASURE_CHEST.iterator(itemType);
        while(itemIterator.hasNext()){
            System.out.println(itemIterator.next().toString());
        }
    }
}
