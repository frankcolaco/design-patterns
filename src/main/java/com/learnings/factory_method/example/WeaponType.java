package com.learnings.factory_method.example;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum WeaponType {

    SHORT_SWORD("short sword"),
    SPEAR("Spear"),
    AXE("Axe"),
    UNDEFINED("");

    private final String title;
}