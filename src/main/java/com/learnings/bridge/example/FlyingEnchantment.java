package com.learnings.bridge.example;

public class FlyingEnchantment implements Enchantment {
    @Override
    public void onActivate() {
        System.out.println("Item begins to glow faintly.");
    }

    @Override
    public void apply() {
        System.out.println("Item flies and strikes the enemies family and returns to owner's hand.");
    }

    @Override
    public void onDeactivate() {
        System.out.println("The item's flow fades");
    }
}
