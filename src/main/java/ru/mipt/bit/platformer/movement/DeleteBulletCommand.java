package ru.mipt.bit.platformer.movement;

import ru.mipt.bit.platformer.GameObjectFactory;
import ru.mipt.bit.platformer.models.Bullet;

public class DeleteBulletCommand implements Command {

    private final Bullet bullet;
    private final GameObjectFactory gameObjectFactory;

    public DeleteBulletCommand(Bullet bullet, GameObjectFactory gameObjectFactory) {
        this.bullet = bullet;
        this.gameObjectFactory = gameObjectFactory;
    }

    @Override
    public void execute() {
        gameObjectFactory.removeBullet(bullet);
    }
}
