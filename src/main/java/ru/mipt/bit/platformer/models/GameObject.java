package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

public abstract class GameObject extends RigidBody {

    protected final Rectangle rectangle;
    protected final TileMovement tileMovement;

    public GameObject(TileMovement tileMovement, GridPoint2 coordinates) {
        super(coordinates);
        this.tileMovement = tileMovement;
        this.rectangle = new Rectangle();
        tileMovement.moveRectangleToTileCenter(rectangle, coordinates);
    }

    @Override
    public Rectangle getRectangle() {
        return rectangle;
    }
}
