package Tehtava16;


public class Demo {
    public static void main(String[] args) {
        Device rario = new Radio();
        SmartRemote smartRemote = new SmartRemote(rario);

        smartRemote.power();
        smartRemote.volumeDown();
        smartRemote.channelUp();
        smartRemote.voiceControl("browse");
        smartRemote.voiceControl("mute");
        rario.printStatus();
    }
}
