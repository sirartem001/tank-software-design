package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.graphics.*;
import ru.mipt.bit.platformer.levels.LoadedLevel;
import ru.mipt.bit.platformer.models.Player;
import ru.mipt.bit.platformer.models.Tree;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.ArrayList;
import java.util.List;

public class GameObjectFactory {
    private TileMovement tileMovement;
    private Texture blueTankTexture;
    private Texture greenTreeTexture;
    private Renderer renderer;

    private Player player;
    private final List<Tree> obstacles = new ArrayList<>();
    private final List<Renderable> renderables = new ArrayList<>();
    private final List<HealthBar> healthBars = new ArrayList<>();

    public GameObjectFactory(TileMovement tileMovement, Texture blueTankTexture, Texture greenTreeTexture, Renderer renderer) {
        this.tileMovement = tileMovement;
        this.blueTankTexture = blueTankTexture;
        this.greenTreeTexture = greenTreeTexture;
        this.renderer = renderer;
    }

    public void createGameObjects(LoadedLevel loadedLevel) {
        player = new Player(tileMovement, loadedLevel.playerStart);
        EntityGraphics playerGraphics = new EntityGraphics(player, new TextureRegion(blueTankTexture), renderer);
        renderables.add(playerGraphics);

        HealthBarImpl playerHealthBar = new HealthBarImpl(player, renderer);
        HealthBar decoratedHealthBar = new HealthBarDecorator(playerHealthBar);
        healthBars.add(decoratedHealthBar);

        for (GridPoint2 pos : loadedLevel.treePositions) {
            addTree(pos);
        }
    }

    private void addTree(GridPoint2 coords) {
        Tree tree = new Tree(tileMovement, coords);
        EntityGraphics treeView = new EntityGraphics(tree, new TextureRegion(greenTreeTexture), renderer);
        obstacles.add(tree);
        renderables.add(treeView);
    }

    public Player getPlayer() {
        return player;
    }

    public List<Tree> getObstacles() {
        return obstacles;
    }

    public List<Renderable> getRenderables() {
        return renderables;
    }

    public List<HealthBar> getHealthBars() {
        return healthBars;
    }
}
