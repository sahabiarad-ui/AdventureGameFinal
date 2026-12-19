package com.aradsahabi.adventuregamefinal;

public class Room {
    private final int row;
    private final int col;
    private boolean blocked;
    private Npc npc;   // empty when no NPC
    private int gold;

    public Room(int row, int col, boolean blocked, int gold) {
        this.row = row;
        this.col = col;
        this.blocked = blocked;
        this.gold = gold;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
    public Npc getNpc() { return npc; }
    public void setNpc(Npc npc) { this.npc = npc; }
    public int getGold() { return gold; }
    public void setGold(int gold) { this.gold = gold; }
}