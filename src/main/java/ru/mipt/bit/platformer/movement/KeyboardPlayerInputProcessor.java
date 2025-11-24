package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import org.springframework.stereotype.Component;
import ru.mipt.bit.platformer.models.Direction;
import ru.mipt.bit.platformer.models.Player;

@Component
public class KeyboardPlayerInputProcessor implements PlayerInputProcessor {
    @Override
    public PlayerMove processInput(Player player, InputController inputController) {
        GridPoint2 current = player.getTank().getCoordinates();
        GridPoint2 target = new GridPoint2(current);
        float rotation = player.getTank().getRotation();
        boolean moved = false;
        Direction direction = player.getTank().getDirection();

        if (inputController.isUpPressed()) {
            target.add(0, 1);
            rotation = 90f;
            moved = true;
            direction = Direction.UP;
        } else if (inputController.isDownPressed()) {
            target.add(0, -1);
            rotation = 270f;
            moved = true;
            direction = Direction.DOWN;
        } else if (inputController.isLeftPressed()) {
            target.add(-1, 0);
            rotation = 180f;
            moved = true;
            direction = Direction.LEFT;
        } else if (inputController.isRightPressed()) {
            target.add(1, 0);
            rotation = 0f;
            moved = true;
            direction = Direction.RIGHT;
        }
        return new PlayerMove(target, rotation, moved, direction);
    }
}
