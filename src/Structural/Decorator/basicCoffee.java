package Structural.Decorator;

public class basicCoffee implements Coffee {
    @Override
    public int getPrice() {
        return 10;
    }
    @Override
    public String getName() {
        return " Basic Coffee";
    }
}
