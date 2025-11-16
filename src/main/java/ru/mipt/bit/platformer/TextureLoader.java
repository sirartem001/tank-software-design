package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;

public class TextureLoader {
    private Texture blueTankTexture;
    private Texture greenTreeTexture;

    public TextureLoader() {
        blueTankTexture = new Texture("images/tank_blue.png");
        greenTreeTexture = new Texture("images/greenTree.png");
    }

    public Texture getBlueTankTexture() {
        return blueTankTexture;
    }

    public Texture getGreenTreeTexture() {
        return greenTreeTexture;
    }

    public void dispose() {
        blueTankTexture.dispose();
        greenTreeTexture.dispose();
    }
}
