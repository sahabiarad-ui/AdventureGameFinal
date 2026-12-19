package com.aradsahabi.adventuregamefinal;

public class Npc {
    private int hitPoints;
    private final int strength;
    private final int dexterity;
    private final int intelligence;

    public Npc() {
        int base = Dice.roll(6);   // same number used for all stats
        hitPoints = base;
        strength = base * 2;
        dexterity = base * 2;
        intelligence = base * 2;
    }

    public int getHitPoints() { return hitPoints; }
    public int getStrength() { return strength; }
    public int getDexterity() { return dexterity; }
    public int getIntelligence() { return intelligence; }
    public boolean isAlive() { return hitPoints > 0; }

    public void takeDamage(int amount) {
        hitPoints -= amount;
        if (hitPoints < 0) hitPoints = 0;
    }
}