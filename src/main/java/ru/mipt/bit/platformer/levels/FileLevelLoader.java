package ru.mipt.bit.platformer.levels;

import com.badlogic.gdx.math.GridPoint2;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileLevelLoader implements LevelLoader {

    private final String path;

    public FileLevelLoader(String path) {
        this.path = path;
    }

    @Override
    public LoadedLevel load() throws IOException {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        int height = lines.size();
        int width = lines.get(0).length();

        List<GridPoint2> trees = new ArrayList<>();
        GridPoint2 playerStart = new GridPoint2(0, 0);

        for (int y = 0; y < height; y++) {
            String row = lines.get(height - y - 1);
            for (int x = 0; x < width; x++) {
                char c = row.charAt(x);
                if (c == 'T') {
                    trees.add(new GridPoint2(x, y));
                } else if (c == 'X') {
                    playerStart = new GridPoint2(x, y);
                }
            }
        }

        return new LoadedLevel(width, height, playerStart, trees);
    }
}