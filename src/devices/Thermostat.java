package devices;

import observer.DeviceEventManager;

public class Thermostat implements Device {
    private final DeviceEventManager eventManager;
    private int temperature;

    public Thermostat(DeviceEventManager eventManager) {
        this.eventManager = eventManager;
        this.temperature = 24;
    }

    public void setTemp(int temperature) {
        this.temperature = temperature;
        eventManager.notify(getName(), "temperature set to " + temperature + "°C");
    }

    public int getTemp() {
        return temperature;
    }

    @Override
    public String getName() {
        return "Thermostat";
    }

    @Override
    public String getStatus() {
        return "Thermostat: " + temperature + "°C";
    }
}
