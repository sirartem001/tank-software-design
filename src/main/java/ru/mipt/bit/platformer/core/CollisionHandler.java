package ru.mipt.bit.platformer.core;

import ru.mipt.bit.platformer.GameObjectFactory;
import ru.mipt.bit.platformer.models.Bullet;
import ru.mipt.bit.platformer.models.Tank;
import ru.mipt.bit.platformer.movement.DeleteBulletCommand;
import ru.mipt.bit.platformer.movement.TakeDamageCommand;

import java.util.ArrayList;
import java.util.List;

public class CollisionHandler {

    private final List<Tank> tanks;
    private final List<Bullet> bullets;
    private final GameObjectFactory gameObjectFactory;

    public CollisionHandler(List<Tank> tanks, List<Bullet> bullets, GameObjectFactory gameObjectFactory) {
        this.tanks = tanks;
        this.bullets = bullets;
        this.gameObjectFactory = gameObjectFactory;
    }

    public void update(float deltaTime) {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        for (Bullet bullet : bullets) {
            // Check for collision with tanks
            for (Tank tank : tanks) {
                if (bullet.getOwner() != tank && bullet.getRectangle().overlaps(tank.getRectangle())) {
                    new TakeDamageCommand(tank, bullet.getDamage()).execute();
                    bulletsToRemove.add(bullet);
                }
            }
            // Check for bullet expiration
            if (bullet.isExpired()) {
                bulletsToRemove.add(bullet);
            }
        }

        for (Bullet bullet : bulletsToRemove) {
            new DeleteBulletCommand(bullet, gameObjectFactory).execute();
        }
    }
}
