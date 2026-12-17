package com.learnings.adapter.educative;

public class Adapter implements IAircraft{

    HotAirBalloon hotAirBalloon;

    public Adapter(HotAirBalloon hotAirBalloon) {
        this.hotAirBalloon = hotAirBalloon;
    }

    @Override
    public void fly() {

        String gasUsed = hotAirBalloon.inflateWithGas();
        hotAirBalloon.fly(gasUsed);

    }
}
