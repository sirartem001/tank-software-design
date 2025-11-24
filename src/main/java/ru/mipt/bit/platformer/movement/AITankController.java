package ru.mipt.bit.platformer.movement;

import ru.mipt.bit.platformer.GameObjectFactory;
import ru.mipt.bit.platformer.models.Direction;
import ru.mipt.bit.platformer.models.Tank;

import java.util.Random;

public class AITankController {
    private final Tank tank;
    private final GameObjectFactory gameObjectFactory;
    private final Random random = new Random();
    private float timeSinceLastDecision = 0f;
    private final float decisionInterval = 1f; // Make a decision every 1 second

    public AITankController(Tank tank, GameObjectFactory gameObjectFactory) {
        this.tank = tank;
        this.gameObjectFactory = gameObjectFactory;
    }

    public void update(float deltaTime) {
        timeSinceLastDecision += deltaTime;
        if (timeSinceLastDecision >= decisionInterval) {
            timeSinceLastDecision = 0;
            makeRandomDecision();
        }
    }

    private void makeRandomDecision() {
        if (random.nextBoolean()) {
            // Move
            Direction randomDirection = Direction.values()[random.nextInt(Direction.values().length)];
            if (!tank.isMoving()) {
                tank.startMovement(randomDirection.getFront(tank.getCoordinates()), randomDirection);
            }
        } else {
            // Shoot
            new ShootCommand(tank, gameObjectFactory).execute();
        }
    }
}
