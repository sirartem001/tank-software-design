package ru.mipt.bit.platformer.levels;

import com.badlogic.gdx.math.GridPoint2;
import java.util.List;

public class LoadedLevel {
    public final int width;
    public final int height;
    public final GridPoint2 playerStart;
    public final List<GridPoint2> treePositions;

    public LoadedLevel(int width, int height, GridPoint2 playerStart, List<GridPoint2> treePositions) {
        this.width = width;
        this.height = height;
        this.playerStart = playerStart;
        this.treePositions = treePositions;
    }
}
