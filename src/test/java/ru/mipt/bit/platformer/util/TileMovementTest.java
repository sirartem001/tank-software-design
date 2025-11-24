package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TileMovementTest {

    private static final int TILE_SIZE = 128;

    private static class DummyLayer extends TiledMapTileLayer {
        public DummyLayer(int width, int height) {
            super(width, height, TILE_SIZE, TILE_SIZE);
        }
    }

    @Test
    void testMoveBetweenTileCenters() {
        TiledMapTileLayer layer = new DummyLayer(10, 10);
        TileMovement movement = new TileMovement();
        movement.setTileLayer(layer);

        Rectangle rect = new Rectangle(0, 0, TILE_SIZE, TILE_SIZE);
        GridPoint2 from = new GridPoint2(0, 0);
        GridPoint2 to = new GridPoint2(1, 0);

        movement.moveRectangleBetweenTileCenters(rect, from, to, 0f);
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertEquals(TILE_SIZE / 2f, center.x, 1e-3);
        assertEquals(TILE_SIZE / 2f, center.y, 1e-3);

        movement.moveRectangleBetweenTileCenters(rect, from, to, 1f);
        rect.getCenter(center);

        assertEquals(1.5f * TILE_SIZE, center.x, 1e-3);
        assertEquals(TILE_SIZE / 2f, center.y, 1e-3);
    }
}
