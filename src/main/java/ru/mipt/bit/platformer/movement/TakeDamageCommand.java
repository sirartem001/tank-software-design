package ru.mipt.bit.platformer.movement;

import ru.mipt.bit.platformer.models.Tank;

public class TakeDamageCommand implements Command {

    private final Tank tank;
    private final int damage;

    public TakeDamageCommand(Tank tank, int damage) {
        this.tank = tank;
        this.damage = damage;
    }

    @Override
    public void execute() {
        tank.takeDamage(damage);
    }
}
