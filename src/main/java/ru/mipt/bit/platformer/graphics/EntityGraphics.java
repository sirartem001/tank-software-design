package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import ru.mipt.bit.platformer.models.RigidBody;

public class EntityGraphics implements Renderable {

    private final RigidBody body;
    private final TextureRegion texture;
    protected final Renderer renderer;

    public EntityGraphics(RigidBody body, TextureRegion texture, Renderer renderer) {
        this.body = body;
        this.texture = texture;
        this.renderer = renderer;
    }

    public void render() {
        renderer.render(body, texture);
    }

    public RigidBody getBody() {
        return body;
    }

    public TextureRegion getTexture() {
        return texture;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    @Override
    public Rectangle getRectangle() {
        return body.getRectangle();
    }

    @Override
    public float getRotation() {
        return body.getRotation();
    }
}
