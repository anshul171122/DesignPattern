package Structural.Bridge;

public class TV implements Device {
    @Override
    public void turnOff() {
        System.out.println("TV off");
    }

    @Override
    public void turnOn() {
        System.out.println("TV on");
    }
}
