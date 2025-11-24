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
    private GdxInputController inputController;
    private ToggleHealthBarCommand toggleHealthBarCommand;
    private ShootCommand shootCommand;

    public InputHandlerSetup(Player player, List<Tree> obstacles, List<HealthBar> healthBars, GameObjectFactory gameObjectFactory, GdxInputController inputController) {
        this.inputController = inputController;
    }

    public void setToggleHealthBarCommand(ToggleHealthBarCommand toggleHealthBarCommand) {
        this.toggleHealthBarCommand = toggleHealthBarCommand;
        inputController.registerCommand(Input.Keys.L, toggleHealthBarCommand);
    }

    public void setShootCommand(ShootCommand shootCommand) {
        this.shootCommand = shootCommand;
        inputController.registerCommand(Input.Keys.SPACE, shootCommand);
    }

    public GdxInputController getInputController() {
        return inputController;
    }
}
