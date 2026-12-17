package com.learnings.adapter.educative;

public class HotAirBalloon {

    private String gasUsed = "Helium";

    public void fly(String gasUsed) {
        System.out.println("Flying with: "+gasUsed);
    }

    public String inflateWithGas(){
        return gasUsed;
    }


}
