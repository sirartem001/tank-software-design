package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.util.TileMovement;

public class Tree extends GameObject {

    public Tree(TileMovement tileMovement, GridPoint2 coordinates) {
        super(tileMovement, coordinates);
    }

    @Override
    public void update(float deltaTime) {
    }
}
