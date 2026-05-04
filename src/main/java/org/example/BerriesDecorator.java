package org.example;

public class BerriesDecorator extends BaseDecorator {
    private static final String ADDITION_NAME = "снежные ягоды";
    private static final int ADDITION_PRICE = 6;

    public BerriesDecorator(Component component) {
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
