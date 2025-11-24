package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.math.Interpolation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.util.TileMovement;

import static ru.mipt.bit.platformer.util.GdxGameUtils.createSingleLayerMapRenderer;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

@Component
public class LevelManager {
    private TiledMap level;
    private MapRenderer levelRenderer;

    @Autowired
    public LevelManager(Batch batch) {
        level = new TmxMapLoader().load("level.tmx");
        levelRenderer = createSingleLayerMapRenderer(level, batch);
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

    public void dispose() {
        level.dispose();
    }
}
