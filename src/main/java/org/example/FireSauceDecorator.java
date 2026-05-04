package org.example;

public class FireSauceDecorator extends BaseDecorator {
    private static final String ADDITION_NAME = "огненный соус";
    private static final int ADDITION_PRICE = 8;

    public FireSauceDecorator(Component component) {
        super(component);
    }

    @Override
    public String getName() {
        return super.getName() + " + " + ADDITION_NAME;
    }

    @Override
    public int getPrice() {
        return super.getPrice() + ADDITION_PRICE;
    }
}
