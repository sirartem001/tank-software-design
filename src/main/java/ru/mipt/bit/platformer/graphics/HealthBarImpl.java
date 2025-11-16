package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import ru.mipt.bit.platformer.models.Player;

public class HealthBarImpl implements HealthBar {
    private final Player player;
    private final Renderer renderer;
    private final ShapeRenderer shapeRenderer;
    private boolean visible = true;

    public HealthBarImpl(Player player, Renderer renderer) {
        this.player = player;
        this.renderer = renderer;
        this.shapeRenderer = new ShapeRenderer();
    }

    @Override
    public void render() {
        if (visible) {
            shapeRenderer.setProjectionMatrix(renderer.getProjectionMatrix());

            shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.rect(
                    player.getRectangle().x + (player.getRectangle().width) + 20,
                    player.getRectangle().y + player.getRectangle().height + 90,
                    50,
                    10
            );
            shapeRenderer.end();

            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.GREEN);
            shapeRenderer.rect(
                    player.getRectangle().x + (player.getRectangle().width) + 20,
                    player.getRectangle().y + player.getRectangle().height + 90,
                    (50 - 2) * (player.getHealth() / 100f),
                    8
            );
            shapeRenderer.end();
        }
    }

    @Override
    public void toggleVisibility() {
        visible = !visible;
    }
}