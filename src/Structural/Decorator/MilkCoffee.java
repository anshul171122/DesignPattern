package Structural.Decorator;

public class MilkCoffee implements Coffee {
    Coffee coffee=new basicCoffee();
    public MilkCoffee(Coffee coffee) {
        this.coffee=coffee;
    }
    @Override
    public int getPrice() {
        return coffee.getPrice()+5;

    }
    @Override
    public String getName() {
        return "Milk Coffee";
    }
}
