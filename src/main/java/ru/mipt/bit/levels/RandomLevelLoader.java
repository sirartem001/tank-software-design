package ru.mipt.bit.platformer.levels;

import com.badlogic.gdx.math.GridPoint2;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomLevelLoader implements LevelLoader {
    private final int width;
    private final int height;
    private final float treeProbability;

    public RandomLevelLoader(int width, int height, float treeProbability) {
        this.width = width;
        this.height = height;
        this.treeProbability = treeProbability;
    }

    @Override
    public LoadedLevel load() {
        Random random = new Random();
        List<GridPoint2> trees = new ArrayList<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (random.nextFloat() < treeProbability) {
                    trees.add(new GridPoint2(x, y));
                }
            }
        }

        GridPoint2 playerStart = new GridPoint2(random.nextInt(width), random.nextInt(height));
        return new LoadedLevel(width, height, playerStart, trees);
    }
}
