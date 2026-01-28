public class Radio implements Device {
    Boolean onOff = true;
    int volume = 30;
    int channel = 90;

    public boolean isEnabled() { return onOff; }
    public void disable() { onOff = false; }
    public int getVolume() { return volume; }
    public void setVolume(int percent) { volume = percent; }
    public int getChannel() { return channel; }
    public void setChannel(int channel) { this.channel = channel; }

    public void printStatus() {
        System.out.println("Radio | On: " + onOff + " Volume: " + volume + " Channel: " + channel);
    }
}
