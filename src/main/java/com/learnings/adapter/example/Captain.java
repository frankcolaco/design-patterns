package com.learnings.adapter.example;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
public class Captain {

    private RowingBoat rowingBoat;

    public void row(){
        rowingBoat.row();
    }


}
