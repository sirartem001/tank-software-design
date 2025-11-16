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
        movement = new TileMovement(layer, Interpolation.linear);

        player = new Player(movement, new GridPoint2(1, 1));
    }

    @Test
    void playerStartsAtCorrectTileCenter() {
        Rectangle rect = player.getRectangle();
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertEquals(1.5f * TILE_SIZE, center.x, 1e-3);
        assertEquals(1.5f * TILE_SIZE, center.y, 1e-3);
    }

    @Test
    void playerMovesToNewTileAfterUpdate() {
        player.startMovement(new GridPoint2(2, 1), 0f);
        player.update(0.2f);

        Rectangle rect = player.getRectangle();
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertTrue(center.x > 1.5f * TILE_SIZE);
        assertEquals(1.5f * TILE_SIZE, center.y, 1e-3);
    }
}
