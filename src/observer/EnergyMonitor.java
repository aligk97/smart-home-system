package observer;

import devices.Light;
import devices.MusicPlayer;
import devices.Television;
import devices.Thermostat;

public class EnergyMonitor implements DeviceObserver {
    private final Light light;
    private final Television television;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    public EnergyMonitor(Light light, Television television, MusicPlayer musicPlayer, Thermostat thermostat) {
        this.light = light;
        this.television = television;
        this.musicPlayer = musicPlayer;
        this.thermostat = thermostat;
    }

    @Override
    public void update(String deviceName, String eventDescription) {
        int total = 0;
        total += (int) (light.getBrightness() * 0.6);
        total += television.isOn() ? 120 : 0;
        total += musicPlayer.isOn() ? 30 : 0;
        total += 15;
        if (deviceName.equals("Curtain")) {
            total += 5;
        }
        System.out.println("[ENERGY] Estimated total: " + total + "W");
    }
}
