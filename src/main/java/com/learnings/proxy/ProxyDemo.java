package com.learnings.proxy;

import com.learnings.proxy.example.IvoryTower;
import com.learnings.proxy.example.Wizard;
import com.learnings.proxy.example.WizardTowerProxy;

public class ProxyDemo {

    public static void main(String[] args) {
        var proxy = new WizardTowerProxy(new IvoryTower());
        proxy.enter(new Wizard("Red wizard"));
        proxy.enter(new Wizard("White wizard"));
        proxy.enter(new Wizard("Black wizard"));
        proxy.enter(new Wizard("Green wizard"));
        proxy.enter(new Wizard("Brown wizard"));
        proxy.enter(new Wizard("Yellow wizard"));
        proxy.enter(new Wizard("Grey wizard"));
    }
}
