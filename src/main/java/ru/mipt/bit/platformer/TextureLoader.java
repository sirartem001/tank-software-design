package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import org.springframework.stereotype.Component;

@Component
public class TextureLoader {
    private Texture blueTankTexture;
    private Texture greenTreeTexture;
    private Texture bulletTexture;

    public TextureLoader() {
        blueTankTexture = new Texture("images/tank_blue.png");
        greenTreeTexture = new Texture("images/greenTree.png");
        bulletTexture = new Texture("images/bullet.png");
    }

    public Texture getBlueTankTexture() {
        return blueTankTexture;
    }

    public Texture getGreenTreeTexture() {
        return greenTreeTexture;
    }

    public Texture getBulletTexture() {
        return bulletTexture;
    }

    public void dispose() {
        blueTankTexture.dispose();
        greenTreeTexture.dispose();
        bulletTexture.dispose();
    }
}
