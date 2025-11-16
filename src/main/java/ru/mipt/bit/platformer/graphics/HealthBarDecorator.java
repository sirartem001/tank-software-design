package ru.mipt.bit.platformer.graphics;

public class HealthBarDecorator implements HealthBar {
    private final HealthBar decoratedHealthBar;

    public HealthBarDecorator(HealthBar decoratedHealthBar) {
        this.decoratedHealthBar = decoratedHealthBar;
    }

    @Override
    public void render() {
        decoratedHealthBar.render();
    }

    @Override
    public void toggleVisibility() {
        decoratedHealthBar.toggleVisibility();
    }
}
