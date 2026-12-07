package com.learnings.prototype.example;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
public class OrcWarlord extends Warlord{

    private final String weapon;

    public OrcWarlord(OrcWarlord orcBeast){
        super(orcBeast);
        this.weapon = orcBeast.weapon;
    }

    @Override
    public String toString(){
        return "Orcish wolf attacks with "+weapon;
    }
}
