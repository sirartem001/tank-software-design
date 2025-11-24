package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

public abstract class GameObject extends RigidBody {

    protected final Rectangle rectangle;
    protected final TileMovement tileMovement;

    public GameObject(TileMovement tileMovement, GridPoint2 coordinates, float tileWidth, float tileHeight) {
        super(coordinates);
        this.tileMovement = tileMovement;
        this.rectangle = new Rectangle(0, 0, tileWidth, tileHeight);
        tileMovement.moveRectangleToTileCenter(rectangle, coordinates);
    }

    @Override
    public Rectangle getRectangle() {
        return rectangle;
    }
}
