package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.io.Serializable;

public class Stock implements Serializable {
    private final String name;
    private double price;

    public Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " - $" + price;
    }
}
