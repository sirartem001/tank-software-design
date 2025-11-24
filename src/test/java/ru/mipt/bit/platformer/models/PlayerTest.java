package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.util.TileMovement;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    private Player player;
    private TileMovement movement;

    private static final int TILE_SIZE = 128;

    @BeforeEach
    void setUp() {
        TiledMapTileLayer layer = new TiledMapTileLayer(10, 10, TILE_SIZE, TILE_SIZE);
        movement = new TileMovement();
        movement.setTileLayer(layer);

        Tank tank = new Tank(movement, new GridPoint2(1, 1), TILE_SIZE, TILE_SIZE);
        player = new Player(tank);
    }

    @Test
    void playerStartsAtCorrectTileCenter() {
        Rectangle rect = player.getTank().getRectangle();
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertEquals(1 * TILE_SIZE + TILE_SIZE / 2f, center.x, 1e-3);
        assertEquals(1 * TILE_SIZE + TILE_SIZE / 2f, center.y, 1e-3);
    }

    @Test
    void playerMovesToNewTileAfterUpdate() {
        player.getTank().startMovement(new GridPoint2(2, 1), Direction.RIGHT);
        player.getTank().update(0.2f);

        Rectangle rect = player.getTank().getRectangle();
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertTrue(center.x > 1 * TILE_SIZE + TILE_SIZE / 2f);
        assertEquals(1 * TILE_SIZE + TILE_SIZE / 2f, center.y, 1e-3);
    }
}
