package com.learnings.builder;

import com.learnings.builder.educative.Director;
import com.learnings.builder.educative.F16AirCraftBuilder;
import com.learnings.builder.example.*;
import com.learnings.visitor.educative.IAirCraft;

public class BuilderDemo {

    public static void main(String[] args) {
        F16AirCraftBuilder f16AirCraftBuilder = new F16AirCraftBuilder();
        Director director = new Director(f16AirCraftBuilder);
        director.construct(false);
        IAirCraft f16 = f16AirCraftBuilder.getResult();

        System.out.println("---- running the Hero builder ----");
        var mage = new Hero.Builder(Profession.MAGE,"Richie")
                .withHairColor(HairColor.BLACK)
                .withWeapon(Weapon.DAGGER)
                .build();
        System.out.println(mage.toString());

        var warrior = new Hero.Builder(Profession.WARRIOR,"Amber")
                .withArmor(Armor.CHAIN_MAIL)
                .withHairColor(HairColor.BLOND)
                .withHairType(HairType.LONG_CURLY)
                .withWeapon(Weapon.SWORD)
                .build();
        System.out.println(warrior.toString());

        var thief = new Hero.Builder(Profession.THIEF,"Desmond")
                .withHairType(HairType.BALD)
                .withWeapon(Weapon.BOW)
                .build();

        System.out.println(thief.toString());

    }
}
