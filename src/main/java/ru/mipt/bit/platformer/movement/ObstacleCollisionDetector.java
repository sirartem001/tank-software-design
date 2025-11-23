package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;

import java.util.List;

public class ObstacleCollisionDetector implements CollisionDetector {
    @Override
    public boolean collides(GridPoint2 target, List<GridPoint2> obstacles) {
        return obstacles.contains(target);
    }
}
