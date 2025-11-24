package ru.mipt.bit.platformer;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.graphics.*;
import ru.mipt.bit.platformer.levels.LoadedLevel;
import ru.mipt.bit.platformer.models.Player;
import ru.mipt.bit.platformer.models.Tank;
import ru.mipt.bit.platformer.models.Tree;
import ru.mipt.bit.platformer.models.Bullet;
import ru.mipt.bit.platformer.models.Direction;
import ru.mipt.bit.platformer.movement.AITankController;
import ru.mipt.bit.platformer.util.TileMovement;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

public class GameObjectFactory {
    private TileMovement tileMovement;
    private Texture blueTankTexture;
    private Texture greenTreeTexture;
    private Renderer renderer;
    private TextureLoader textureLoader;
    private LevelManager levelManager;

    private Player player;
    private final List<Tree> obstacles = new ArrayList<>();
    private final List<Renderable> renderables = new ArrayList<>();
    private final List<HealthBar> healthBars = new ArrayList<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private final List<Tank> tanks = new ArrayList<>();
    private final List<AITankController> aiTankControllers = new ArrayList<>();

    @Autowired
    public GameObjectFactory(TileMovement tileMovement, GraphicsInitializer graphicsInitializer, TextureLoader textureLoader, LevelManager levelManager) {
        this.tileMovement = tileMovement;
        this.textureLoader = textureLoader;
        this.levelManager = levelManager;
        this.blueTankTexture = textureLoader.getBlueTankTexture();
        this.greenTreeTexture = textureLoader.getGreenTreeTexture();
        this.renderer = graphicsInitializer.getRenderer();
    }

    public List<AITankController> getAITankControllers() {
        return aiTankControllers;
    }

    public void createGameObjects(LoadedLevel loadedLevel) {
        Tank tank = new Tank(tileMovement, loadedLevel.playerStart, levelManager.getTileWidth(), levelManager.getTileHeight());
        player = new Player(tank);
        tanks.add(tank);
        EntityGraphics playerGraphics = new EntityGraphics(tank, new TextureRegion(blueTankTexture), renderer);
        renderables.add(playerGraphics);

        HealthBarImpl playerHealthBar = new HealthBarImpl(tank, renderer);
        HealthBar decoratedHealthBar = new HealthBarDecorator(playerHealthBar);
        healthBars.add(decoratedHealthBar);

        for (GridPoint2 pos : loadedLevel.treePositions) {
            addTree(pos);
        }

        createAITank(new GridPoint2(5, 5));
    }

    public void createAITank(GridPoint2 startCoordinates) {
        Tank tank = new Tank(tileMovement, startCoordinates, levelManager.getTileWidth(), levelManager.getTileHeight());
        AITankController controller = new AITankController(tank, this);
        aiTankControllers.add(controller);
        tanks.add(tank);
        EntityGraphics tankGraphics = new EntityGraphics(tank, new TextureRegion(blueTankTexture), renderer);
        renderables.add(tankGraphics);
        HealthBarImpl healthBar = new HealthBarImpl(tank, renderer);
        HealthBar decoratedHealthBar = new HealthBarDecorator(healthBar);
        healthBars.add(decoratedHealthBar);
    }

    public Bullet createBullet(GridPoint2 startCoordinates, Direction direction, float speed, int damage, Tank owner) {
        // Assuming bulletTexture exists and is loaded
        Texture bulletTexture = textureLoader.getBulletTexture(); // Need to add this to TextureLoader
        Bullet bullet = new Bullet(startCoordinates, direction, speed, damage, levelManager.getTileWidth(), levelManager.getTileHeight(), owner);
        BulletGraphics bulletGraphics = new BulletGraphics(bullet, bulletTexture, renderer);
        renderables.add(bulletGraphics);
        bullets.add(bullet);
        return bullet;
    }

    public void removeBullet(Bullet bullet) {
        bullets.remove(bullet);
        renderables.removeIf(renderable -> (renderable instanceof EntityGraphics) && ((EntityGraphics) renderable).getBody() == bullet);
    }

    private void addTree(GridPoint2 coords) {
        Tree tree = new Tree(tileMovement, coords, levelManager.getTileWidth(), levelManager.getTileHeight());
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

    public List<Bullet> getBullets() {
        return bullets;
    }

    public List<Tank> getTanks() {
        return tanks;
    }

    public List<GridPoint2> getObstacleCoords() {
        List<GridPoint2> coords = new ArrayList<>();
        for (Tree tree : obstacles) {
            coords.add(tree.getCoordinates());
        }
        return coords;
    }
}
