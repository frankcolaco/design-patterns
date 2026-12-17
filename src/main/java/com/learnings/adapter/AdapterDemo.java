package com.learnings.adapter;

import com.learnings.adapter.educative.Adapter;
import com.learnings.adapter.educative.HotAirBalloon;
import com.learnings.adapter.example.Captain;
import com.learnings.adapter.example.FishingBoatAdapter;

public class AdapterDemo {

    public static void main(String[] args) {
        HotAirBalloon hotAirBalloon = new HotAirBalloon();
        Adapter hotAirBalloonAdapter = new Adapter(hotAirBalloon);

        hotAirBalloonAdapter.fly();

        System.out.println("--- different example ---");

        var captain = new Captain(new FishingBoatAdapter());
        captain.row();
    }
}
