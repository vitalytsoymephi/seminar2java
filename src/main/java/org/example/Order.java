package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private final String name;
    private final int price;
    private final LocalDateTime time;

    public Order(Component component) {
        this(component.getName(), component.getPrice());
    }

    public Order(String name, int price) {
        this.name = name;
        this.price = price;
        this.time = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        return time.format(formatter) + " | " + name + " | " + price + " септимов";
    }
}
