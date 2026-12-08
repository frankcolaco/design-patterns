package com.learnings.factory_method.example;

public record OrcWeapon(WeaponType type) implements Weapon{
    @Override
    public WeaponType weaponType() {
        return type;
    }

    @Override
    public String toString() {
        return "an orcish "+type;
    }
}
