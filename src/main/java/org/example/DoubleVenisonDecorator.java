package org.example;

public class DoubleVenisonDecorator extends BaseDecorator {
    private static final String ADDITION_NAME = "двойная порция оленины";
    private static final int ADDITION_PRICE = 20;

    public DoubleVenisonDecorator(Component component) {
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
