package com.learnings.factory_method.educative;

public class F16BAircraft extends F16Aircraft{
    @Override
    protected F16Aircraft makeF16() {
        super.makeF16();
        engine = new F16BAircraftEngine();
        return this;
    }
}
