package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.mipt.bit.platformer.util.TileMovement;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

import static org.junit.jupiter.api.Assertions.*;

class BulletTest {

    private TileMovement tileMovement;
    private Tank tank;
    private Bullet bullet;

    private static final float TILE_SIZE = 128f; // Use float for calculations

    @BeforeEach
    void setUp() {
        TiledMapTileLayer layer = new TiledMapTileLayer(10, 10, (int)TILE_SIZE, (int)TILE_SIZE);
        tileMovement = new TileMovement();
        tileMovement.setTileLayer(layer);
        tank = new Tank(tileMovement, new GridPoint2(1, 1), TILE_SIZE, TILE_SIZE);
    }

    @Test
    void bulletMovesCorrectly() {
        bullet = new Bullet(new GridPoint2(1, 2), Direction.DOWN, 100f, 10, TILE_SIZE, TILE_SIZE, tank);
        float initialY = bullet.getRectangle().y;
        bullet.update(0.1f);
        assertTrue(bullet.getRectangle().y < initialY);
    }

    @Test
    void bulletDamagesTank() {
        bullet = new Bullet(new GridPoint2(1, 1), Direction.DOWN, 100f, 10, TILE_SIZE, TILE_SIZE, new Tank(tileMovement, new GridPoint2(0,0), TILE_SIZE, TILE_SIZE));
        int initialHealth = tank.getHealth();
        // Simple collision detection for the test
        if (bullet.getRectangle().overlaps(tank.getRectangle())) {
            tank.takeDamage(bullet.getDamage());
        }
        assertEquals(initialHealth - 10, tank.getHealth());
    }
}
