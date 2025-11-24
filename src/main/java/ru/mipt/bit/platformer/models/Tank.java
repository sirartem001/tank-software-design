package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.util.TileMovement;

import static com.badlogic.gdx.math.MathUtils.isEqual;

public class Tank extends GameObject {

    private static final float MOVEMENT_SPEED = 0.4f;

    private final GridPoint2 previousCoordinates;
    private final GridPoint2 destinationCoordinates;
    private float movementProgress = 1f;
    private Direction direction = Direction.UP;

    private int health = 100;

    public Tank(TileMovement tileMovement, GridPoint2 startCoordinates, float tileWidth, float tileHeight) {
        super(tileMovement, startCoordinates, tileWidth, tileHeight);
        this.previousCoordinates = new GridPoint2(startCoordinates);
        this.destinationCoordinates = new GridPoint2(startCoordinates);
    }

    public Direction getDirection() {
        return direction;
    }

    public int getHealth() {
        return health;
    }
    
    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    @Override
    public void update(float deltaTime) {
        if (movementProgress < 1f) {
            movementProgress = Math.min(1f, movementProgress + deltaTime / MOVEMENT_SPEED);
            if (isEqual(movementProgress, 1f)) {
                coordinates.set(destinationCoordinates);
            }
        }

        tileMovement.moveRectangleBetweenTileCenters(
                rectangle,
                previousCoordinates,
                destinationCoordinates,
                movementProgress
        );
    }

    public void startMovement(GridPoint2 newDestination, Direction direction) {
        if (isMoving()) return;
        previousCoordinates.set(coordinates);
        destinationCoordinates.set(newDestination);
        this.rotation = direction.getRotation();
        this.direction = direction;
        this.movementProgress = 0f;
    }

    public boolean isMoving() {
        return movementProgress < 1f;
    }
}
