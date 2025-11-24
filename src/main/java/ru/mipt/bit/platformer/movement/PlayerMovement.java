package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.models.Player;

import java.util.List;

public class PlayerMovement implements InputHandler {

    private Player player;
    private final List<GridPoint2> obstacles;
    private final InputController inputController;
    private final PlayerInputProcessor playerInputProcessor;
    private final CollisionDetector collisionDetector;

    public PlayerMovement(List<GridPoint2> obstacles, InputController inputController, PlayerInputProcessor playerInputProcessor, CollisionDetector collisionDetector) {
        this.obstacles = obstacles;
        this.inputController = inputController;
        this.playerInputProcessor = playerInputProcessor;
        this.collisionDetector = collisionDetector;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    @Override
    public void handleInput(float deltaTime) {
        if (player.getTank().isMoving()) return;

        PlayerMove playerMove = playerInputProcessor.processInput(player, inputController);

        if (playerMove.moved) {
            if (!collisionDetector.collides(playerMove.target, obstacles)) {
                player.getTank().startMovement(playerMove.target, playerMove.direction);
            } else {
                player.getTank().takeDamage(10);
                player.getTank().startMovement(player.getTank().getCoordinates(), playerMove.direction);
            }
        }
    }
}
