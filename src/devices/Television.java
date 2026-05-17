package devices;

import observer.DeviceEventManager;

public class Television implements Device {
    private final DeviceEventManager eventManager;
    private boolean isOn;
    private String source;

    public Television(DeviceEventManager eventManager) {
        this.eventManager = eventManager;
        this.isOn = false;
        this.source = "None";
    }

    public void turnOn() {
        this.isOn = true;
        eventManager.notify(getName(), "turned on");
    }

    public void turnOff() {
        this.isOn = false;
        this.source = "None";
        eventManager.notify(getName(), "turned off");
    }

    public void setSource(String source) {
        this.source = source;
        this.isOn = true;
        eventManager.notify(getName(), "source set to " + source);
    }

    public String getSource() {
        return source;
    }

    public boolean isOn() {
        return isOn;
    }

    @Override
    public String getName() {
        return "Television";
    }

    @Override
    public String getStatus() {
        if (!isOn) return "Television: OFF";
        return "Television: ON (" + source + ")";
    }
}
