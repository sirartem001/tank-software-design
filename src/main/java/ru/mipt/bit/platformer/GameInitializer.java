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
import ru.mipt.bit.platformer.core.CollisionHandler;

import java.io.IOException;
import java.util.List;

import ru.mipt.bit.platformer.movement.CollisionDetector;

public class GameInitializer {

    private GraphicsInitializer graphicsInitializer;
    private TextureLoader textureLoader;
    private LevelManager levelManager;
    private GameObjectFactory gameObjectFactory;
    private InputHandlerSetup inputHandlerSetup;
    private CollisionHandler collisionHandler;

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
                graphicsInitializer.getRenderer(),
                textureLoader,
                levelManager
        );
        gameObjectFactory.createGameObjects(loaded);

        inputHandlerSetup = new InputHandlerSetup(
                gameObjectFactory.getPlayer(),
                gameObjectFactory.getObstacles(),
                gameObjectFactory.getHealthBars(),
                gameObjectFactory
        );
        collisionHandler = new CollisionHandler(
                gameObjectFactory.getTanks(),
                gameObjectFactory.getBullets(),
                gameObjectFactory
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

    public List<ru.mipt.bit.platformer.models.Bullet> getBullets() {
        return gameObjectFactory.getBullets();
    }

    public List<ru.mipt.bit.platformer.models.Tank> getTanks() {
        return gameObjectFactory.getTanks();
    }

    public List<ru.mipt.bit.platformer.movement.AITankController> getAITankControllers() {
        return gameObjectFactory.getAITankControllers();
    }

    public PlayerMovement getPlayerInputHandler() {
        return inputHandlerSetup.getPlayerInputHandler();
    }

    public GdxInputController getInputController() {
        return inputHandlerSetup.getInputController();
    }

    public CollisionHandler getCollisionHandler() {
        return collisionHandler;
    }

    public void dispose() {
        graphicsInitializer.dispose();
        textureLoader.dispose();
        levelManager.dispose();
    }
}