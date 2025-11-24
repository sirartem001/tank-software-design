package ru.mipt.bit.platformer.movement;

import ru.mipt.bit.platformer.graphics.HealthBar;

import java.util.List;

public class ToggleHealthBarCommand implements Command {
    private final List<HealthBar> healthBars;

    public ToggleHealthBarCommand(List<HealthBar> healthBars) {
        this.healthBars = healthBars;
    }

    @Override
    public void execute() {
        for (HealthBar healthBar : healthBars) {
            healthBar.toggleVisibility();
        }
    }
}
