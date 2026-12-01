package com.learnings.proxy.educative;

public class DroneProxy implements IDrone {
    @Override
    public void turnLeft() {
        // forward request to the real drone to
        // turn left over the internet
    }

    @Override
    public void turnRight() {
        // forward request to the real drone to
        // turn right over the internet
    }

    @Override
    public void fireMissile() {
        // forward request to the real drone to
        // fire missile
    }
}
