package com.learnings.prototype.example;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@RequiredArgsConstructor
public class OrcMage extends Mage{

    private final String weapon;

    public OrcMage(OrcMage orcBeast){
        super(orcBeast);
        this.weapon = orcBeast.weapon;
    }

    @Override
    public String toString(){
        return "Orcish wolf attacks with "+weapon;
    }
}
