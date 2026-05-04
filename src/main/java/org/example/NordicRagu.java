package org.example;


public class NordicRagu implements Component {
    private final String name;
    private final int price;

    public NordicRagu() {
        this.name = "Нордское рагу";
        this.price = 50;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPrice() {
        return price;
    }
}
