package ru.mipt.bit.platformer.util;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.Rectangle;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.LevelManager;

import static ru.mipt.bit.platformer.util.GdxGameUtils.moveRectangleAtTileCenter;
import static ru.mipt.bit.platformer.util.GdxGameUtils.getSingleLayer;

@Component
public class TileMovement {

    private TiledMapTileLayer tileLayer;
    private final Interpolation interpolation = Interpolation.smooth; // Keep this as a constant or inject if needed

    @Autowired @Lazy
    private LevelManager levelManager;

    public TileMovement() {
    }

    @PostConstruct
    public void init() {
        this.tileLayer = getSingleLayer(levelManager.getLevel());
    }

    public void setTileLayer(TiledMapTileLayer tileLayer) {
        this.tileLayer = tileLayer;
    }

    public Rectangle moveRectangleBetweenTileCenters(Rectangle rectangle, GridPoint2 fromTileCoordinates, GridPoint2 toTileCoordinates, float progress) {
        moveRectangleAtTileCenter(tileLayer, rectangle, fromTileCoordinates);
        float fromTileBottomLeftX = rectangle.x;
        float fromTileBottomLeftY = rectangle.y;

        moveRectangleAtTileCenter(tileLayer, rectangle, toTileCoordinates);
        float toTileBottomLeftX = rectangle.x;
        float toTileBottomLeftY = rectangle.y;

        float intermediateBottomLeftX = interpolation.apply(fromTileBottomLeftX, toTileBottomLeftX, progress);
        float intermediateBottomLeftY = interpolation.apply(fromTileBottomLeftY, toTileBottomLeftY, progress);

        return rectangle
                .setX(intermediateBottomLeftX)
                .setY(intermediateBottomLeftY);
    }

    public Rectangle moveRectangleToTileCenter(Rectangle rectangle, GridPoint2 coordinates) {
        return moveRectangleAtTileCenter(tileLayer, rectangle, coordinates);
    };
}
