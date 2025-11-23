package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.math.GridPoint2;
import ru.mipt.bit.platformer.models.Player;

public interface PlayerInputProcessor {
    PlayerMove processInput(Player player, InputController inputController);
}