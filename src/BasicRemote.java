public class BasicRemote implements Remote {
    Device d;

    public BasicRemote(Device d) {
        this.d = d;
    }

    public void power() {
        d.disable();
    }

    public void volumeUp() {
        d.setVolume(d.getVolume() + 5);
    }

    public void volumeDown() {
        d.setVolume(d.getVolume() - 5);
    }

    public void channelUp() {
        d.setChannel(d.getChannel() + 1);
    }

    public void channelDown() {
        d.setChannel(d.getChannel() - 1);
    }
}
