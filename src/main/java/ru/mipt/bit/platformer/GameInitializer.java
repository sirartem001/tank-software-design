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
import ru.mipt.bit.platformer.movement.ToggleHealthBarCommand;
import ru.mipt.bit.platformer.movement.ShootCommand;

import java.io.IOException;
import java.util.List;

import ru.mipt.bit.platformer.movement.CollisionDetector;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class GameInitializer {

    @Autowired
    private GraphicsInitializer graphicsInitializer;
    @Autowired
    private TextureLoader textureLoader;
    @Autowired
    private LevelManager levelManager;
    @Autowired
    private GameObjectFactory gameObjectFactory;
    @Autowired
    private InputHandlerSetup inputHandlerSetup;
    @Autowired
    private CollisionHandler collisionHandler;
    @Autowired
    private FileLevelLoader fileLevelLoader;
    @Autowired
    private RandomLevelLoader randomLevelLoader;
    @Autowired
    private PlayerMovement playerMovement;
    @Autowired
    private TileMovement tileMovement;

    public GameInitializer() {
    }

    public void initializeGame(boolean loadFromFile) throws IOException {
        LoadedLevel loaded;
        LevelLoader levelLoader;
        if (loadFromFile) {
            levelLoader = fileLevelLoader;
        } else {
            levelLoader = randomLevelLoader;
        }
        loaded = levelLoader.load();

        gameObjectFactory.createGameObjects(loaded);

        ToggleHealthBarCommand toggleHealthBarCommand = new ToggleHealthBarCommand(gameObjectFactory.getHealthBars());
        ShootCommand shootCommand = new ShootCommand(gameObjectFactory.getPlayer().getTank(), gameObjectFactory);

        inputHandlerSetup.setToggleHealthBarCommand(toggleHealthBarCommand);
        inputHandlerSetup.setShootCommand(shootCommand);

        playerMovement.setPlayer(gameObjectFactory.getPlayer());


        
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
        return playerMovement;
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