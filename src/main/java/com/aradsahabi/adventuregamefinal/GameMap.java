package com.aradsahabi.adventuregamefinal;

import java.util.ArrayList;

public class GameMap {
    public static final int SIZE = 10;

    private final ArrayList<ArrayList<Room>> map = new ArrayList<>();

    public GameMap() {
        for (int r = 0; r < SIZE; r++) {
            ArrayList<Room> rowList = new ArrayList<>();
            for (int c = 0; c < SIZE; c++) {
                boolean blocked = Dice.roll(5) == 1;
                int gold = Dice.roll(50);
                rowList.add(new Room(r, c, blocked, gold));
            }
            map.add(rowList);
        }
        getRoom(0, 0).setBlocked(false);
    }

    public Room getRoom(int r, int c) {
        return map.get(r).get(c);
    }

    public boolean canMove(int r, int c) {
        if (r < 0 || r >= SIZE) return false;
        if (c < 0 || c >= SIZE) return false;
        return !map.get(r).get(c).isBlocked();
    }
}