package Structural.Bridge;

public class BasicRemote extends Remote {
    boolean isOn = false;
    Device device;
    public BasicRemote(Device device) {
        this.device = device;
        super(device);
    }
    @Override
    public void toggle() {
        if (!isOn) {
            System.out.println("turning on with basic remote");
            device.turnOn();
            isOn=true;
        }
        else{
            System.out.println("turning off with basic remote");
            device.turnOff();
            isOn=false;
        }
    }
}
