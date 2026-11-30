package com.learnings.observer.example;

import lombok.Getter;

import java.util.Locale;

@Getter
public enum WeatherType {

    SUNNY("Sunny"),
    RAINY("Rainy"),
    WINDY("Windy"),
    COLD("Cold");

    private String description;

    WeatherType(String description){
        this.description = description;
    }

    @Override
    public String toString() {
        return this.description.toLowerCase(Locale.ROOT);
    }
}
