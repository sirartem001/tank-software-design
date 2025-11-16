package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;

public class PlayerMove {
    public final GridPoint2 target;
    public final float rotation;
    public final boolean moved;

    public PlayerMove(GridPoint2 target, float rotation, boolean moved) {
        this.target = target;
        this.rotation = rotation;
        this.moved = moved;
    }
}
