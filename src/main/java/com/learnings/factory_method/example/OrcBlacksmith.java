package com.learnings.factory_method.example;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

public class OrcBlacksmith implements Blacksmith{
    private static final Map<WeaponType,OrcWeapon> ORCARSENAL;

    static{
        ORCARSENAL = new EnumMap<>(WeaponType.class);
        Arrays.stream(WeaponType.values()).forEach(type -> ORCARSENAL.put(type, new OrcWeapon(type)));
    }

    @Override
    public Weapon manufactureWeapon(WeaponType type) {
        return ORCARSENAL.get(type);
    }

    @Override
    public String toString() {
        return "This is orc blacksmith";
    }
}
