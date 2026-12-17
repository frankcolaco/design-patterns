package com.learnings.adapter.example;

public class FishingBoatAdapter implements RowingBoat{

    private FishingBoat fishingBoat = new FishingBoat();

    @Override
    public void row() {
        fishingBoat.sail();
    }
}
