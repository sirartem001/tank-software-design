package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.models.Direction;

public class PlayerMove {
    public final GridPoint2 target;
    public final float rotation;
    public final boolean moved;
    public final Direction direction;

    public PlayerMove(GridPoint2 target, float rotation, boolean moved, Direction direction) {
        this.target = target;
        this.rotation = rotation;
        this.moved = moved;
        this.direction = direction;
    }
}
