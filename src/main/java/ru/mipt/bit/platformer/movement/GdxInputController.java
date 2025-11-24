package ru.mipt.bit.platformer.movement;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class GdxInputController implements InputController {

    private final Map<Integer, Command> commands = new HashMap<>();

    @Override
    public boolean isUpPressed() { return Gdx.input.isKeyPressed(Input.Keys.W); }

    @Override
    public boolean isDownPressed() { return Gdx.input.isKeyPressed(Input.Keys.S); }

    @Override
    public boolean isLeftPressed() { return Gdx.input.isKeyPressed(Input.Keys.A); }

    @Override
    public boolean isRightPressed() { return Gdx.input.isKeyPressed(Input.Keys.D); }

    @Override
    public boolean isSpacePressed() { return Gdx.input.isKeyPressed(Input.Keys.SPACE); }

    public void registerCommand(int key, Command command) {
        commands.put(key, command);
    }

    @Override
    public void handleCommands() {
        for (Map.Entry<Integer, Command> entry : commands.entrySet()) {
            if (Gdx.input.isKeyJustPressed(entry.getKey())) {
                entry.getValue().execute();
            }
        }
    }
}
