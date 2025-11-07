package Structural.Bridge;

public class AC implements Device {
    @Override
    public void turnOff() {
        System.out.println("turning off ac");
    }

    @Override
    public void turnOn() {
        System.out.println("turning on ac");
    }
}
