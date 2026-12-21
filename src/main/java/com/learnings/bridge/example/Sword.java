package com.learnings.bridge.example;

public class Sword implements Weapon {

    final Enchantment enchantment;

    public Sword(Enchantment enchantment) {
        this.enchantment = enchantment;
    }

    @Override
    public void wield() {
        System.out.println("Sword is wielded");
        enchantment.onActivate();
    }

    @Override
    public void swing() {
        System.out.println("Sword is swung");
        enchantment.apply();
    }

    @Override
    public void unwield() {
        System.out.println("The sword is unwielded");
        enchantment.onDeactivate();
    }

    @Override
    public Enchantment getEnchantment() {
        return enchantment;
    }
}
