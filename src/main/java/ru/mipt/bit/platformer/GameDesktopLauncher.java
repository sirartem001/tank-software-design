package ru.mipt.bit.platformer;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapRenderer;

import ru.mipt.bit.platformer.graphics.*;
import ru.mipt.bit.platformer.movement.*;
import ru.mipt.bit.platformer.models.*;

import java.io.IOException;
import java.util.List;

import static com.badlogic.gdx.graphics.GL20.GL_COLOR_BUFFER_BIT;

public class GameDesktopLauncher implements ApplicationListener {

    private GameInitializer gameInitializer;

    private Batch batch;
    private Renderer renderer;
    private MapRenderer levelRenderer;
    private Player player;
    private List<Renderable> renderables;
    private List<HealthBar> healthBars;
    private PlayerMovement playerInputHandler;
    private GdxInputController inputController;

    @Override
    public void create() {
        gameInitializer = new GameInitializer();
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
        playerInputHandler = gameInitializer.getPlayerInputHandler();
        inputController = gameInitializer.getInputController();
    }

    private void clearScreen() {
        Gdx.gl.glClearColor(0f, 0f, 0.2f, 1f);
        Gdx.gl.glClear(GL_COLOR_BUFFER_BIT);
    }

    private void handleInput(float deltaTime) {
        inputController.handleCommands();
        playerInputHandler.handleInput(deltaTime);
        player.update(deltaTime);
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
    }

    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setWindowedMode(1280, 1024);
        new Lwjgl3Application(new GameDesktopLauncher(), config);
    }
}