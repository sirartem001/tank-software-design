package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import ru.mipt.bit.platformer.graphics.*;
import ru.mipt.bit.platformer.levels.FileLevelLoader;
import ru.mipt.bit.platformer.levels.LoadedLevel;
import ru.mipt.bit.platformer.levels.RandomLevelLoader;
import ru.mipt.bit.platformer.levels.LevelLoader;
import ru.mipt.bit.platformer.models.Player;
import ru.mipt.bit.platformer.models.Tree;
import ru.mipt.bit.platformer.movement.GdxInputController;
import ru.mipt.bit.platformer.movement.PlayerMovement;
import ru.mipt.bit.platformer.util.TileMovement;

import java.io.IOException;
import java.util.List;

public class GameInitializer {

    private GraphicsInitializer graphicsInitializer;
    private TextureLoader textureLoader;
    private LevelManager levelManager;
    private GameObjectFactory gameObjectFactory;
    private InputHandlerSetup inputHandlerSetup;

    public GameInitializer() {
        graphicsInitializer = new GraphicsInitializer();
    }

    public void initializeGame(boolean loadFromFile) throws IOException {
        textureLoader = new TextureLoader();

        LoadedLevel loaded;
        LevelLoader levelLoader;
        if (loadFromFile) {
            levelLoader = new FileLevelLoader("levels/level1.txt");
        } else {
            levelLoader = new RandomLevelLoader(10, 6, 0.2f);
        }
        loaded = levelLoader.load();

        levelManager = new LevelManager(graphicsInitializer.getBatch());

        gameObjectFactory = new GameObjectFactory(
                levelManager.getTileMovement(),
                textureLoader.getBlueTankTexture(),
                textureLoader.getGreenTreeTexture(),
                graphicsInitializer.getRenderer()
        );
        gameObjectFactory.createGameObjects(loaded);

        inputHandlerSetup = new InputHandlerSetup(
                gameObjectFactory.getPlayer(),
                gameObjectFactory.getObstacles(),
                gameObjectFactory.getHealthBars()
        );
    }

    public Batch getBatch() {
        return graphicsInitializer.getBatch();
    }

    public Renderer getRenderer() {
        return graphicsInitializer.getRenderer();
    }

    public TiledMap getLevel() {
        return levelManager.getLevel();
    }

    public MapRenderer getLevelRenderer() {
        return levelManager.getLevelRenderer();
    }

    public TileMovement getTileMovement() {
        return levelManager.getTileMovement();
    }

    public Texture getBlueTankTexture() {
        return textureLoader.getBlueTankTexture();
    }

    public Texture getGreenTreeTexture() {
        return textureLoader.getGreenTreeTexture();
    }

    public Player getPlayer() {
        return gameObjectFactory.getPlayer();
    }

    public List<Tree> getObstacles() {
        return gameObjectFactory.getObstacles();
    }

    public List<Renderable> getRenderables() {
        return gameObjectFactory.getRenderables();
    }

    public List<HealthBar> getHealthBars() {
        return gameObjectFactory.getHealthBars();
    }

    public PlayerMovement getPlayerInputHandler() {
        return inputHandlerSetup.getPlayerInputHandler();
    }

    public GdxInputController getInputController() {
        return inputHandlerSetup.getInputController();
    }

    public void dispose() {
        graphicsInitializer.dispose();
        textureLoader.dispose();
        levelManager.dispose();
    }
}