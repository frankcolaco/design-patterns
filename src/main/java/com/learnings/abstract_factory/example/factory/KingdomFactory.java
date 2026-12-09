package com.learnings.abstract_factory.example.factory;

import com.learnings.abstract_factory.example.pojo.Army;
import com.learnings.abstract_factory.example.pojo.Castle;
import com.learnings.abstract_factory.example.pojo.King;

public interface KingdomFactory {

    Castle createCastle();
    King createKing();
    Army createArmy();
}
