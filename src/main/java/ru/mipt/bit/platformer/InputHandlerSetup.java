package ru.mipt.bit.platformer;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.graphics.HealthBar;
import ru.mipt.bit.platformer.models.Player;
import ru.mipt.bit.platformer.models.Tree;
import ru.mipt.bit.platformer.movement.*;

import java.util.ArrayList;
import java.util.List;

public class InputHandlerSetup {
    private PlayerMovement playerInputHandler;
    private GdxInputController inputController;

    public InputHandlerSetup(Player player, List<Tree> obstacles, List<HealthBar> healthBars, GameObjectFactory gameObjectFactory) {
        inputController = new GdxInputController();
        Command toggleHealthBarCommand = new ToggleHealthBarCommand(healthBars);
        inputController.registerCommand(Input.Keys.L, toggleHealthBarCommand);

        // New: Register ShootCommand
        Command shootCommand = new ShootCommand(player.getTank(), gameObjectFactory);
        inputController.registerCommand(Input.Keys.SPACE, shootCommand);

        playerInputHandler = new PlayerMovement(player, getObstacleCoords(obstacles), inputController, new KeyboardPlayerInputProcessor(), new ObstacleCollisionDetector());
    }

    private List<GridPoint2> getObstacleCoords(List<Tree> obstacles) {
        List<GridPoint2> coords = new ArrayList<>();
        for (Tree tree : obstacles) {
            coords.add(tree.getCoordinates());
        }
        return coords;
    }

    public PlayerMovement getPlayerInputHandler() {
        return playerInputHandler;
    }

    public GdxInputController getInputController() {
        return inputController;
    }
}
