package com.aradsahabi.adventuregamefinal;

import java.util.Random;

public class Dice {
    private static final Random RNG = new Random();

    // returns 1..sides
    public static int roll(int sides) {
        return RNG.nextInt(sides) + 1;
    }
}