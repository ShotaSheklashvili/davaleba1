public class Tv implements Device {
    Boolean onOff = true;
    int volume = 50;
    int channel = 1;

    public boolean isEnabled() { return onOff; }
    public void disable() { onOff = false; }
    public int getVolume() { return volume; }
    public void setVolume(int percent) { volume = percent; }
    public int getChannel() { return channel; }
    public void setChannel(int channel) { this.channel = channel; }

    public void printStatus() {
        System.out.println("TV | On: " + onOff + " Volume: " + volume + " Channel: " + channel);
    }
}
