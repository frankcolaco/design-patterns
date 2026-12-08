package com.learnings.factory_method.educative;

public class F16AAircraft extends F16Aircraft{

    @Override
    public F16Aircraft makeF16(){
        super.makeF16();
        engine = new F16AAircraftEngine();
        return this;
    }
}
