package com.learnings.bridge;

import com.learnings.bridge.educative.AbstractCorolla;
import com.learnings.bridge.educative.Corolla_L;
import com.learnings.bridge.educative.Corolla_L_Impl_AsiaPacific;
import com.learnings.bridge.educative.Corolla_L_Impl_NorthAmerica;
import com.learnings.bridge.example.FlyingEnchantment;
import com.learnings.bridge.example.Hammer;
import com.learnings.bridge.example.SoulEatingEnchantment;
import com.learnings.bridge.example.Sword;

public class BridgeDemo {

    public static void main(String[] args) {

        AbstractCorolla myCorolla = new Corolla_L(new Corolla_L_Impl_AsiaPacific());
        System.out.println(myCorolla.isCarRightHanded());

        myCorolla.setCorollaImpl(new Corolla_L_Impl_NorthAmerica());
        System.out.println(myCorolla.isCarRightHanded());

        System.out.println("--- running different example ---");

        System.out.println();
        System.out.println("The knight receives an enchanted sword");
        var enchantedSword = new Sword(new SoulEatingEnchantment());
        enchantedSword.wield();
        enchantedSword.swing();
        enchantedSword.unwield();

        System.out.println("The valkyrie receives an enchanted hammer");
        var enchantedHammer = new Hammer(new FlyingEnchantment());
        enchantedHammer.wield();
        enchantedHammer.swing();
        enchantedHammer.unwield();
    }
}
