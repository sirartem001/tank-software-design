package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

public class Tree extends GameObject {

    public Tree(TileMovement tileMovement, GridPoint2 coordinates, float tileWidth, float tileHeight) {
        super(tileMovement, coordinates, tileWidth, tileHeight);
    }

    @Override
    public void update(float deltaTime) {
    }
}
