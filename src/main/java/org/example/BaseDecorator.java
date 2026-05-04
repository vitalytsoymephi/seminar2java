package org.example;

public abstract class BaseDecorator implements Component {
    private final Component component;

    protected BaseDecorator(Component component) {
        if (component == null) {
            throw new IllegalArgumentException("Внутренний компонент не может быть null");
        }
        this.component = component;
    }

    @Override
    public String getName() {
        return component.getName();
    }

    @Override
    public int getPrice() {
        return component.getPrice();
    }
}
