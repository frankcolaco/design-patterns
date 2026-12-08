package com.learnings.factory_method;

import com.learnings.factory_method.educative.*;
import com.learnings.factory_method.example.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class FactoryDemo {

    public static void main(String[] args) {

        F16 f16A = SimpleF16Factory.makeF16("A");
        F16 f16B = SimpleF16Factory.makeF16("B");

        f16A.fly();
        f16B.fly();

        System.out.println("--- Running factory_method method example ---");
        Collection<F16Aircraft> myAirForce = new ArrayList<>();

        F16Aircraft f16AAircraft = new F16AAircraft();
        F16Aircraft f16BAircraft = new F16BAircraft();

        myAirForce.addAll(Arrays.asList(f16AAircraft,f16BAircraft));

        for(F16Aircraft aircrafts:myAirForce){
            aircrafts.fly();
        }

        System.out.println("--- running blacksmith example ---");

        Blacksmith blacksmith = new OrcBlacksmith();
        Weapon weapon = blacksmith.manufactureWeapon(WeaponType.SPEAR);
        System.out.println(blacksmith+" Manufactured: "+weapon);

        weapon = blacksmith.manufactureWeapon(WeaponType.AXE);
        System.out.println(blacksmith+" Manufactured: "+weapon);

        blacksmith = new ElfBlacksmith();
        weapon = blacksmith.manufactureWeapon(WeaponType.SPEAR);
        System.out.println(blacksmith+" Manufactured: "+weapon);

        weapon = blacksmith.manufactureWeapon(WeaponType.AXE);
        System.out.println(blacksmith+" Manufactured: "+weapon);

    }
}
