package ru.mipt.bit.platformer.models;

public class Player {
    private final Tank tank;

    public Player(Tank tank) {
        this.tank = tank;
    }

    public Tank getTank() {
        return tank;
    }
}
