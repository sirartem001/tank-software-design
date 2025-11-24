package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import ru.mipt.bit.platformer.graphics.*;
import ru.mipt.bit.platformer.movement.*;
import ru.mipt.bit.platformer.models.*;

import java.io.IOException;
import java.util.List;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private GameInitializer gameInitializer;
    private AnnotationConfigApplicationContext context;

    private Batch batch;
    private Renderer renderer;
    private MapRenderer levelRenderer;
    private Player player;
    private List<Renderable> renderables;
    private List<HealthBar> healthBars;
    private List<Bullet> bullets;
    private List<AITankController> aiTankControllers;
    private PlayerMovement playerInputHandler;
    private GdxInputController inputController;
    private ru.mipt.bit.platformer.core.CollisionHandler collisionHandler;

    @Override
    public void create() {
        context = new AnnotationConfigApplicationContext(GdxConfiguration.class, GameConfiguration.class);
        gameInitializer = context.getBean(GameInitializer.class);
        try {
            gameInitializer.initializeGame(false);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        batch = gameInitializer.getBatch();
        renderer = gameInitializer.getRenderer();
        levelRenderer = gameInitializer.getLevelRenderer();
        player = gameInitializer.getPlayer();
        renderables = gameInitializer.getRenderables();
        healthBars = gameInitializer.getHealthBars();
        bullets = gameInitializer.getBullets();
        aiTankControllers = gameInitializer.getAITankControllers();
        playerInputHandler = gameInitializer.getPlayerInputHandler();
        inputController = gameInitializer.getInputController();
        collisionHandler = gameInitializer.getCollisionHandler();
    }

    private void clearScreen() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);
    }

    private void handleInput(float deltaTime) {
        inputController.handleCommands();
        playerInputHandler.handleInput(deltaTime);
        for (Tank tank : gameInitializer.getTanks()) {
            tank.update(deltaTime);
        }
        for (Bullet bullet : bullets) {
            bullet.update(deltaTime);
        }
        for (AITankController controller : aiTankControllers) {
            controller.update(deltaTime);
        }
    }

    private void drawObjects(){
        batch.begin();
        for (Renderable renderable : renderables) {
            if (renderable instanceof EntityGraphics) {
                ((EntityGraphics) renderable).render();
            }
        }
        batch.end();

        for (HealthBar healthBar : healthBars) {
            healthBar.render();
        }
    }

    @Override
    public void render() {
        clearScreen();

        float deltaTime = Gdx.graphics.getDeltaTime();

        handleInput(deltaTime);
        collisionHandler.update(deltaTime);

        levelRenderer.render();

        drawObjects();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void dispose() {
        gameInitializer.dispose();
        context.close();
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}