package devices;

import observer.Subject;

public class Thermostat implements Device {
    private final Subject eventManager;
    private int temperature;

    public Thermostat(Subject eventManager) {
        this.eventManager = eventManager;
        this.temperature = 24;
    }

    public void setTemp(int temperature) {
        this.temperature = temperature;
        eventManager.notify(getName(), "temperature set to " + temperature + "\u00B0C");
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
        return "Thermostat: " + temperature + "\u00B0C";
    }
}
