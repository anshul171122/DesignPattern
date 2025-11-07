package Structural.Adapter;

public class Adapter implements AdapterIntf {
    Wav wav = new Wav();
    @Override
    public void play(String type,String file) {
        System.out.println("Playing from 3rd party");
        wav.playWav(type);
        System.out.println("Type " + type + "Playing " + file);
    }
}
