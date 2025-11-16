package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.models.Player;

public class KeyboardPlayerInputProcessor implements PlayerInputProcessor {
    @Override
    public PlayerMove processInput(Player player, InputController inputController) {
        GridPoint2 current = player.getCoordinates();
        GridPoint2 target = new GridPoint2(current);
        float rotation = player.getRotation();
        boolean moved = false;

        if (inputController.isUpPressed()) {
            target.add(0, 1);
            rotation = 90f;
            moved = true;
        } else if (inputController.isDownPressed()) {
            target.add(0, -1);
            rotation = 270f;
            moved = true;
        } else if (inputController.isLeftPressed()) {
            target.add(-1, 0);
            rotation = 180f;
            moved = true;
        } else if (inputController.isRightPressed()) {
            target.add(1, 0);
            rotation = 0f;
            moved = true;
        }
        return new PlayerMove(target, rotation, moved);
    }
}
