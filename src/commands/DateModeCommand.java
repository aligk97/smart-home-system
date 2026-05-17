package commands;

import devices.Curtain;
import devices.Light;
import devices.MusicPlayer;
import devices.Thermostat;

public class DateModeCommand implements ModeCommand {
    private final Light light;
    private final Curtain curtain;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    private int oldBrightness;
    private boolean oldLightOn;
    private boolean oldCurtainOpen;
    private boolean oldMusicOn;
    private int oldMusicVolume;
    private String oldPlaylist;
    private int oldTemp;

    public DateModeCommand(Light light, Curtain curtain, MusicPlayer musicPlayer, Thermostat thermostat) {
        this.light = light;
        this.curtain = curtain;
        this.musicPlayer = musicPlayer;
        this.thermostat = thermostat;
    }

    @Override
    public void execute() {
        oldBrightness = light.getBrightness();
        oldLightOn = light.isOn();
        oldCurtainOpen = curtain.isOpen();
        oldMusicOn = musicPlayer.isOn();
        oldMusicVolume = musicPlayer.getVolume();
        oldPlaylist = musicPlayer.getPlaylist();
        oldTemp = thermostat.getTemp();

        light.dim(30);
        curtain.open();
        musicPlayer.play("Jazz Playlist");
        musicPlayer.setVolume(40);
        thermostat.setTemp(22);
    }

    @Override
    public void undo() {
        if (oldLightOn) {
            light.dim(oldBrightness);
        } else {
            light.turnOff();
        }

        if (oldCurtainOpen) {
            curtain.open();
        } else {
            curtain.close();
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
        return "Date Mode";
    }
}
