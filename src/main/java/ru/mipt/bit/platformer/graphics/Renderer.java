package ru.mipt.bit.platformer.graphics;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Matrix4;

public interface Renderer {
    void render(Renderable renderable, TextureRegion textureRegion);
    Matrix4 getProjectionMatrix();
}
