package ru.mipt.bit.platformer.levels;

import java.io.IOException;

public interface LevelLoader {
    LoadedLevel load() throws IOException;
}
