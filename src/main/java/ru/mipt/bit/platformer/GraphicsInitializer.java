package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.graphics.LibGdxRenderer;
import ru.mipt.bit.platformer.graphics.Renderer;

@Component
public class GraphicsInitializer {
    private Batch batch;
    private Renderer renderer;

    public GraphicsInitializer(Batch batch) {
        this.batch = batch;
        renderer = new LibGdxRenderer(batch);
    }

    public Batch getBatch() {
        return batch;
    }

    public Renderer getRenderer() {
        return renderer;
    }

    public void dispose() {
        batch.dispose();
    }
}
