package devices;

import observer.DeviceEventManager;

public class Curtain implements Device {
    private final DeviceEventManager eventManager;
    private boolean open;

    public Curtain(DeviceEventManager eventManager) {
        this.eventManager = eventManager;
        this.open = true;
    }

    public void open() {
        this.open = true;
        eventManager.notify(getName(), "opened");
    }

    public void close() {
        this.open = false;
        eventManager.notify(getName(), "closed");
    }

    public boolean isOpen() {
        return open;
    }

    @Override
    public String getName() {
        return "Curtain";
    }

    @Override
    public String getStatus() {
        return open ? "Curtain: OPEN" : "Curtain: CLOSED";
    }
}
