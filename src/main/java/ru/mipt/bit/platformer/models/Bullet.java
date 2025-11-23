package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import ru.mipt.bit.platformer.util.TileMovement;

public class Bullet extends RigidBody {

    private final Vector2 pixelCoordinates;
    private final Vector2 velocity;
    private final int damage;
    private final Rectangle rectangle;
    private final Tank owner;
    private float lifetime = 2f; // 2 seconds

    public Bullet(GridPoint2 startCoordinates, Direction direction, float speed, int damage, float tileWidth, float tileHeight, Tank owner) {
        super(startCoordinates); // RigidBody's coordinates remain tile-based
        this.damage = damage;
        this.velocity = new Vector2(direction.getVector().x, direction.getVector().y).scl(speed);
        this.rotation = direction.getRotation();
        this.owner = owner;

        // Initialize pixel coordinates based on start tile
        this.pixelCoordinates = new Vector2(
            startCoordinates.x * tileWidth + tileWidth / 2f,
            startCoordinates.y * tileHeight + tileHeight / 2f
        );

        this.rectangle = new Rectangle(0, 0, 15, 15); // 15x15 pixel bullet
        this.rectangle.setCenter(this.pixelCoordinates);
    }

    @Override
    public void update(float deltaTime) {
        pixelCoordinates.add(velocity.x * deltaTime, velocity.y * deltaTime);
        rectangle.setCenter(pixelCoordinates);
        lifetime -= deltaTime;
        // The GridPoint2 coordinates from RigidBody are not updated by the bullet's movement.
        // They represent the initial tile.
    }

    @Override
    public Rectangle getRectangle() {
        return rectangle;
    }

    public int getDamage() {
        return damage;
    }

    public boolean isExpired() {
        return lifetime <= 0;
    }

    public Tank getOwner() {
        return owner;
    }
}