package ru.mipt.bit.platformer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.mipt.bit.platformer.movement.InputController;
import ru.mipt.bit.platformer.movement.PlayerMovement;
import ru.mipt.bit.platformer.core.CollisionHandler;
import ru.mipt.bit.platformer.movement.PlayerInputProcessor;
import ru.mipt.bit.platformer.movement.CollisionDetector;
import ru.mipt.bit.platformer.movement.ToggleHealthBarCommand;
import ru.mipt.bit.platformer.movement.ShootCommand;
import ru.mipt.bit.platformer.levels.FileLevelLoader;
import ru.mipt.bit.platformer.levels.RandomLevelLoader;
import ru.mipt.bit.platformer.util.TileMovement;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.graphics.g2d.Batch;
import ru.mipt.bit.platformer.movement.GdxInputController;

@Configuration
@ComponentScan("ru.mipt.bit.platformer")
public class GameConfiguration {

    @Bean
    public LevelManager levelManager(Batch batch) {
        return new LevelManager(batch);
    }

    @Bean
    public GameObjectFactory gameObjectFactory(TileMovement tileMovement, GraphicsInitializer graphicsInitializer, TextureLoader textureLoader, LevelManager levelManager) {
        return new GameObjectFactory(tileMovement, graphicsInitializer, textureLoader, levelManager);
    }

    @Bean
    public InputHandlerSetup inputHandlerSetup(GameObjectFactory gameObjectFactory, GdxInputController inputController) {
        return new InputHandlerSetup(
                gameObjectFactory.getPlayer(),
                gameObjectFactory.getObstacles(),
                gameObjectFactory.getHealthBars(),
                gameObjectFactory,
                inputController
        );
    }

    @Bean
    public CollisionHandler collisionHandler(GameObjectFactory gameObjectFactory) {
        return new CollisionHandler(
                gameObjectFactory.getTanks(),
                gameObjectFactory.getBullets(),
                gameObjectFactory
        );
    }

    @Bean
    public PlayerMovement playerMovement(GameObjectFactory gameObjectFactory, InputController inputController, PlayerInputProcessor playerInputProcessor, CollisionDetector collisionDetector) {
        return new PlayerMovement(
                gameObjectFactory.getObstacleCoords(),
                inputController,
                playerInputProcessor,
                collisionDetector
        );
    }

    @Bean
    public FileLevelLoader fileLevelLoader() {
        return new FileLevelLoader("levels/level1.txt");
    }

    @Bean
    public RandomLevelLoader randomLevelLoader() {
        return new RandomLevelLoader(10, 6, 0.2f);
    }
}
