package Structural.Bridge;

public class AdvancedRemote extends Remote {
    boolean isOn=true;
    Device device;
    public AdvancedRemote(Device device) {
        this.device = device;
        super(device);
    }
    @Override
    public void toggle() {
        if (!isOn) {
            System.out.println("turning on with advanced remote");
            device.turnOn();
            isOn=true;
        }
        else{

            System.out.println("turning off with advanced remote");
            device.turnOff();
            isOn=false;
        }

    }
}
