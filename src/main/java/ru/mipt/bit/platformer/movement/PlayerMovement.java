package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.models.Player;

import java.util.List;

public class PlayerMovement implements InputHandler {

    private final Player player;
    private final List<GridPoint2> obstacles;
    private final InputController inputController;
    private final PlayerInputProcessor playerInputProcessor;
    private final CollisionDetector collisionDetector;

    public PlayerMovement(Player player, List<GridPoint2> obstacles, InputController inputController, PlayerInputProcessor playerInputProcessor, CollisionDetector collisionDetector) {
        this.player = player;
        this.obstacles = obstacles;
        this.inputController = inputController;
        this.playerInputProcessor = playerInputProcessor;
        this.collisionDetector = collisionDetector;
    }

    @Override
    public void handleInput(float deltaTime) {
        if (player.isMoving()) return;

        PlayerMove playerMove = playerInputProcessor.processInput(player, inputController);

        if (playerMove.moved) {
            if (!collisionDetector.collides(playerMove.target, obstacles)) {
                player.startMovement(playerMove.target, playerMove.rotation);
            } else {
                player.takeDamage(10);
                player.startMovement(player.getCoordinates(), playerMove.rotation);
            }
        }
    }
}
