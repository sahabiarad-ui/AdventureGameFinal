package com.aradsahabi.adventuregamefinal;

public class Player {
    public static final int MAX_HP = 20;

    private int hitPoints = MAX_HP;
    private final int strength;
    private final int dexterity;
    private final int intelligence;
    private int gold = 0;
    private int row;
    private int col;

    public Player(int startRow, int startCol) {
        strength = rollThreeDice();
        dexterity = rollThreeDice();
        intelligence = rollThreeDice();
        row = startRow;
        col = startCol;
    }

    private int rollThreeDice() {
        return Dice.roll(6) + Dice.roll(6) + Dice.roll(6);
    }

    public int getHitPoints() { return hitPoints; }
    public int getStrength() { return strength; }
    public int getDexterity() { return dexterity; }
    public int getIntelligence() { return intelligence; }
    public int getGold() { return gold; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isAlive() { return hitPoints > 0; }

    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public void addGold(int amount) { gold += amount; }

    public void takeDamage(int amount) {
        hitPoints -= amount;
        if (hitPoints < 0) hitPoints = 0;
    }

    public void healFully() { hitPoints = MAX_HP; }
}