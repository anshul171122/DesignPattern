package Structural.Adapter;

public class AudioPlayer implements AdapterIntf {
    Adapter adapter=new Adapter();
    public void play(String type,String file) {
        if (type.equalsIgnoreCase("WAV")) {
            adapter.play(type, file);
        } else {
            System.out.println("Type " + type + "Playing " + file);
        }
    }
}
