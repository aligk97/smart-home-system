package devices;

import observer.DeviceEventManager;

public class MusicPlayer implements Device {
    private final DeviceEventManager eventManager;
    private boolean isOn;
    private int volume;
    private String playlist;

    public MusicPlayer(DeviceEventManager eventManager) {
        this.eventManager = eventManager;
        this.isOn = false;
        this.volume = 0;
        this.playlist = "None";
    }

    public void play(String playlist) {
        this.playlist = playlist;
        this.isOn = true;
        eventManager.notify(getName(), "playing " + playlist);
    }

    public void stop() {
        this.isOn = false;
        this.playlist = "None";
        this.volume = 0;
        eventManager.notify(getName(), "stopped");
    }

    public void setVolume(int volume) {
        if (volume < 0) volume = 0;
        if (volume > 100) volume = 100;
        this.volume = volume;
        eventManager.notify(getName(), "volume set to " + volume);
    }

    public int getVolume() {
        return volume;
    }

    public String getPlaylist() {
        return playlist;
    }

    public boolean isOn() {
        return isOn;
    }

    @Override
    public String getName() {
        return "MusicPlayer";
    }

    @Override
    public String getStatus() {
        if (!isOn) return "MusicPlayer: OFF";
        return "MusicPlayer: ON (" + playlist + ", vol " + volume + ")";
    }
}
