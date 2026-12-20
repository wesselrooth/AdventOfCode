package com.example.AdventOfCode;

import java.util.Arrays;

public enum WayPoint {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');
    private final char character;

    WayPoint(char character) {
        this.character = character;
    }
    public static WayPoint fromChar(char input) {
        return Arrays.stream(values())
                .filter(wayPoint -> wayPoint.character == Character.toLowerCase(input))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown waypoint: " + input));
    }

}
