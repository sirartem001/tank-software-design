package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.GameObjectFactory;
import ru.mipt.bit.platformer.models.Bullet;
import ru.mipt.bit.platformer.models.Direction;
import ru.mipt.bit.platformer.models.Tank;

public class ShootCommand implements Command {

    private final Tank tank;
    private final GameObjectFactory gameObjectFactory;

    private static final float BULLET_SPEED = 500f;
    private static final int BULLET_DAMAGE = 20;

    public ShootCommand(Tank tank, GameObjectFactory gameObjectFactory) {
        this.tank = tank;
        this.gameObjectFactory = gameObjectFactory;
    }

    @Override
    public void execute() {
        // Get tank's current position and direction
        GridPoint2 tankPosition = tank.getCoordinates();
        Direction tankDirection = tank.getDirection();

        // Create bullet
        Bullet bullet = gameObjectFactory.createBullet(tankDirection.getFront(tankPosition), tankDirection, BULLET_SPEED, BULLET_DAMAGE, tank);
    }
}
