package devices;

import observer.DeviceEventManager;

public class Light implements Device {
    private final DeviceEventManager eventManager;
    private boolean isOn;
    private int brightness;

    public Light(DeviceEventManager eventManager) {
        this.eventManager = eventManager;
        this.isOn = true;
        this.brightness = 100;
    }

    public void turnOn() {
        this.isOn = true;
        eventManager.notify(getName(), "turned on");
    }

    public void turnOff() {
        this.isOn = false;
        this.brightness = 0;
        eventManager.notify(getName(), "turned off");
    }

    public void dim(int level) {
        if (level < 0) level = 0;
        if (level > 100) level = 100;
        this.brightness = level;
        this.isOn = (level > 0);
        eventManager.notify(getName(), "brightness changed to " + level + "%");
    }

    public int getBrightness() {
        return brightness;
    }

    public boolean isOn() {
        return isOn;
    }

    @Override
    public String getName() {
        return "Light";
    }

    @Override
    public String getStatus() {
        if (!isOn) return "Light: OFF";
        return "Light: ON " + brightness + "%";
    }
}
