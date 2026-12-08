package com.learnings.factory_method.example;

public record ElfWeapon(WeaponType type) implements Weapon {
    @Override
    public String toString() {
        return "an elven " + type;
    }

    @Override
    public WeaponType weaponType() {
        return type;
    }
}
