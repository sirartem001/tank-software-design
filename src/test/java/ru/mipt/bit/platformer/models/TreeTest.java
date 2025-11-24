package ru.mipt.bit.platformer.models;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import org.junit.jupiter.api.Test;
import ru.mipt.bit.platformer.util.TileMovement;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TreeTest {

    @Test
    void treeIsPositionedAtTileCenter() {
        TiledMapTileLayer layer = new TiledMapTileLayer(10, 10, 128, 128);
        TileMovement movement = new TileMovement();
        movement.setTileLayer(layer);
        Tree tree = new Tree(movement, new GridPoint2(3, 2), 128, 128);

        Rectangle rect = tree.getRectangle();
        Vector2 center = new Vector2();
        rect.getCenter(center);

        assertEquals(3.5f * 128, center.x, 1e-3);
        assertEquals(2.5f * 128, center.y, 1e-3);
    }
}
