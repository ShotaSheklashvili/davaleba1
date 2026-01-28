public class AdvancedRemote extends BasicRemote {

    public AdvancedRemote(Device d) {
        super(d);
    }

    public void mute() {
        d.setVolume(0);
    }
}
