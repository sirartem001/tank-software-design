package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import ru.mipt.bit.platformer.models.Bullet;

public class BulletGraphics extends EntityGraphics {
    public BulletGraphics(Bullet bullet, Texture texture, Renderer renderer) {
        super(bullet, new TextureRegion(texture), renderer);
    }
}
