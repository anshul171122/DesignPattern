package Structural.Bridge;

public abstract class Remote {
    Device device;
    public Remote(Device device) {
        this.device = device;
    }
    public abstract void toggle();
}
