package com.aradsahabi.adventuregamefinal;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.util.ArrayList;
import java.util.Collections;

public class HelloController {
    @FXML private Label statsLabel;
    @FXML private Label locationLabel;
    @FXML private TextArea logArea;
    @FXML private Button northButton, southButton, eastButton, westButton;
    @FXML private Button fightButton, runButton, searchButton, sleepButton;

    private GameMap gameMap;
    private Player player;
    private int prevRow = -1;
    private int prevCol = -1;
    private boolean gameOver = false;

    @FXML
    public void initialize() {
        gameMap = new GameMap();
        player = new Player(0, 0);
        log("Your adventure begins.");
        enterRoom();
    }

    private Room currentRoom() {
        return gameMap.getRoom(player.getRow(), player.getCol());
    }

    private void log(String message) {
        logArea.appendText(message + "\n");
    }

    @FXML private void onNorth() { move(-1, 0); }
    @FXML private void onSouth() { move(1, 0); }
    @FXML private void onEast()  { move(0, 1); }
    @FXML private void onWest()  { move(0, -1); }

    private void move(int dRow, int dCol) {
        int newRow = player.getRow() + dRow;
        int newCol = player.getCol() + dCol;
        if (!gameMap.canMove(newRow, newCol)) return;

        prevRow = player.getRow();
        prevCol = player.getCol();
        player.setPosition(newRow, newCol);
        enterRoom();
    }

    private void enterRoom() {
        Room room = currentRoom();
        log("You enter room (" + room.getRow() + ", " + room.getCol() + ").");
        if (room.getNpc() == null && Dice.roll(2) == 1) {
            room.setNpc(new Npc());
        }

        if (room.getNpc() != null) {
            log("A monster is here! (HP " + room.getNpc().getHitPoints() + ")");
        } else {
            log("The room is quiet.");
        }
        updateUi();
    }

    @FXML
    private void onFight() {
        Room room = currentRoom();
        Npc npc = room.getNpc();
        if (npc == null) return;

        if (Dice.roll(20) >= npc.getDexterity()) {
            int damage = player.getStrength() / 3;
            npc.takeDamage(damage);
            log("You hit the monster for " + damage + ".");
        } else {
            log("You miss.");
        }

        if (npc.isAlive()) {
            monsterAttack(npc);
        } else {
            log("You defeated the monster!");
            room.setNpc(null);
        }
        updateUi();
    }

    private void monsterAttack(Npc npc) {
        if (Dice.roll(20) >= player.getDexterity()) {
            int damage = Math.max(1, npc.getStrength() / 3);
            player.takeDamage(damage);
            log("The monster hits you for " + damage + ".");
        } else {
            log("The monster misses.");
        }
    }

    @FXML
    private void onRun() {
        Npc npc = currentRoom().getNpc();
        if (npc == null) return;

        log("You try to run away!");
        if (Dice.roll(20) < npc.getIntelligence()) {
            log("The monster saw you.");
            monsterAttack(npc);
        }
        if (player.isAlive()) {
            flee();
        } else {
            updateUi();
        }
    }
    private void flee() {
        int destRow = -1;
        int destCol = -1;

        if (prevRow >= 0 && gameMap.canMove(prevRow, prevCol)) {
            destRow = prevRow;
            destCol = prevCol;
        } else {
            int[][] dirs = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};
            ArrayList<int[]> options = new ArrayList<>();
            for (int[] d : dirs) {
                if (gameMap.canMove(player.getRow() + d[0], player.getCol() + d[1])) {
                    options.add(d);
                }
            }
            if (!options.isEmpty()) {
                Collections.shuffle(options);
                destRow = player.getRow() + options.get(0)[0];
                destCol = player.getCol() + options.get(0)[1];
            }
        }

        if (destRow < 0) {
            log("There is nowhere to run!");
            updateUi();
            return;
        }

        prevRow = player.getRow();
        prevCol = player.getCol();
        player.setPosition(destRow, destCol);
        enterRoom();
    }

    @FXML
    private void onSearch() {
        Room room = currentRoom();
        if (Dice.roll(20) < player.getIntelligence()) {
            if (room.getGold() > 0) {
                log("You found " + room.getGold() + " gold!");
                player.addGold(room.getGold());
                room.setGold(0);
            } else {
                log("You searched but the gold here is already gone.");
            }
        } else {
            log("You search the room but find nothing.");
        }
        updateUi();
    }

    @FXML
    private void onSleep() {
        player.healFully();
        log("You sleep and recover all your hit points.");

        if (Dice.roll(6) == 1) {
            Room room = currentRoom();
            Npc npc = new Npc();
            room.setNpc(npc);
            log("A monster found you while you slept!");
            monsterAttack(npc);
        }
        updateUi();
    }


    private void updateUi() {
        if (!player.isAlive() && !gameOver) {
            gameOver = true;
            log("You died. Game over.");
        }

        Room room = currentRoom();
        boolean hasNpc = room.getNpc() != null;
        boolean alive = player.isAlive();
        int r = player.getRow();
        int c = player.getCol();

        statsLabel.setText("HP: " + player.getHitPoints() + "/" + Player.MAX_HP
                + "   STR: " + player.getStrength()
                + "   DEX: " + player.getDexterity()
                + "   INT: " + player.getIntelligence()
                + "   Gold: " + player.getGold());
        locationLabel.setText("Room (" + r + ", " + c + ")");

        northButton.setDisable(!alive || hasNpc || !gameMap.canMove(r - 1, c));
        southButton.setDisable(!alive || hasNpc || !gameMap.canMove(r + 1, c));
        eastButton.setDisable(!alive || hasNpc || !gameMap.canMove(r, c + 1));
        westButton.setDisable(!alive || hasNpc || !gameMap.canMove(r, c - 1));

        fightButton.setDisable(!alive || !hasNpc);
        runButton.setDisable(!alive || !hasNpc);
        searchButton.setDisable(!alive || hasNpc);
        sleepButton.setDisable(!alive || hasNpc);
    }
}