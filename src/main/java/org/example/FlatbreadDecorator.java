package org.example;

public class FlatbreadDecorator extends BaseDecorator {
    private static final String ADDITION_NAME = "нордская лепёшка";
    private static final int ADDITION_PRICE = 7;

    public FlatbreadDecorator(Component component) {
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
