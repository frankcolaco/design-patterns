package com.learnings.bridge.example;

public class Hammer implements Weapon{

    final Enchantment enchantment;

    public Hammer(Enchantment enchantment) {
        this.enchantment = enchantment;
    }

    @Override
    public void wield() {
        System.out.println("Hammer is wielded");
        enchantment.onActivate();
    }

    @Override
    public void swing() {
        System.out.println("Hammer is swung");
        enchantment.apply();
    }

    @Override
    public void unwield() {
        System.out.println("The Hammer is unwielded");
        enchantment.onDeactivate();
    }

    @Override
    public Enchantment getEnchantment() {
        return enchantment;
    }
}
