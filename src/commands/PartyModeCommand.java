package commands;

import devices.Light;
import devices.MusicPlayer;
import devices.Thermostat;

public class PartyModeCommand implements ModeCommand {
    private final Light light;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    private int oldBrightness;
    private boolean oldLightOn;
    private boolean oldMusicOn;
    private int oldMusicVolume;
    private String oldPlaylist;
    private int oldTemp;

    public PartyModeCommand(Light light, MusicPlayer musicPlayer, Thermostat thermostat) {
        this.light = light;
        this.musicPlayer = musicPlayer;
        this.thermostat = thermostat;
    }

    @Override
    public void execute() {
        oldBrightness = light.getBrightness();
        oldLightOn = light.isOn();
        oldMusicOn = musicPlayer.isOn();
        oldMusicVolume = musicPlayer.getVolume();
        oldPlaylist = musicPlayer.getPlaylist();
        oldTemp = thermostat.getTemp();

        light.dim(100);
        musicPlayer.play("Party Mix");
        musicPlayer.setVolume(90);
        thermostat.setTemp(20);
    }

    @Override
    public void undo() {
        if (oldLightOn) {
            light.dim(oldBrightness);
        } else {
            light.turnOff();
        }

        if (oldMusicOn) {
            musicPlayer.play(oldPlaylist);
            musicPlayer.setVolume(oldMusicVolume);
        } else {
            musicPlayer.stop();
        }

        thermostat.setTemp(oldTemp);
    }

    @Override
    public String getModeName() {
        return "Party Mode";
    }
}
