package com.learnings.factory_method.educative;

public class F16Aircraft {

    IEngine engine;
    ICockpit cockpit;

    protected F16Aircraft makeF16() {

        engine = new F16Engine();
        cockpit = new F16Cockpit();
        return this;
    }

    public void taxi(){
        System.out.println("F16 is taxing on the runway.. !");
    }

    public void fly(){
        F16Aircraft f16 = makeF16();
        f16.taxi();
        System.out.println("F16 is in the air...! with engine:: "+engine);
    }
}

interface IEngine{}
interface ICockpit{}

class F16Engine implements IEngine{}

class F16AAircraftEngine implements IEngine{
    @Override
    public String toString() {
        return "F16AAircraftEngine";
    }
}

class F16BAircraftEngine implements IEngine{
    @Override
    public String toString() {
        return "F16BAircraftEngine";
    }
}

class F16Cockpit implements ICockpit{}


