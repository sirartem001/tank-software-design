package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import ru.mipt.bit.platformer.models.Tank;

public class HealthBarImpl implements HealthBar {
    private final Tank tank;
    private final Renderer renderer;
    private final ShapeRenderer shapeRenderer;
    private boolean visible = true;

    public HealthBarImpl(Tank tank, Renderer renderer) {
        this.tank = tank;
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
                    tank.getRectangle().x + (tank.getRectangle().width) / 2f - 42,
                    tank.getRectangle().y + tank.getRectangle().height / 2f,
                    50,
                    10
            );
            shapeRenderer.end();

            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(Color.GREEN);
            shapeRenderer.rect(
                    tank.getRectangle().x + (tank.getRectangle().width) / 2f - 42,
                    tank.getRectangle().y + tank.getRectangle().height / 2f,
                    (50 - 2) * (tank.getHealth() / 100f),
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