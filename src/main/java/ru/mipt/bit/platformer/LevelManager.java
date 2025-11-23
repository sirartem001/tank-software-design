package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Interpolation;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

public class LevelManager {
    private TiledMap level;
    private MapRenderer levelRenderer;
    private TileMovement tileMovement;

    public LevelManager(Batch batch) {
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
        TiledMapTileLayer groundLayer = getSingleLayer(level);
        tileMovement = new TileMovement(groundLayer, Interpolation.smooth);
    }

    public float getTileWidth() {
        TiledMapTileLayer layer = (TiledMapTileLayer) level.getLayers().get(0);
        return layer.getTileWidth();
    }

    public float getTileHeight() {
        TiledMapTileLayer layer = (TiledMapTileLayer) level.getLayers().get(0);
        return layer.getTileHeight();
    }

    public TiledMap getLevel() {
        return level;
    }

    public MapRenderer getLevelRenderer() {
        return levelRenderer;
    }

    public TileMovement getTileMovement() {
        return tileMovement;
    }

    public void dispose() {
        level.dispose();
    }
}
