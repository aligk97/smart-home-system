package commands;

import devices.Light;
import devices.MusicPlayer;
import devices.Television;
import devices.Thermostat;

public class StudyModeCommand implements ModeCommand {
    private final Light light;
    private final Television television;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    private int oldBrightness;
    private boolean oldLightOn;
    private boolean oldTvOn;
    private String oldTvSource;
    private boolean oldMusicOn;
    private int oldMusicVolume;
    private String oldPlaylist;
    private int oldTemp;

    public StudyModeCommand(Light light, Television television, MusicPlayer musicPlayer, Thermostat thermostat) {
        this.light = light;
        this.television = television;
        this.musicPlayer = musicPlayer;
        this.thermostat = thermostat;
    }

    @Override
    public void execute() {
        oldBrightness = light.getBrightness();
        oldLightOn = light.isOn();
        oldTvOn = television.isOn();
        oldTvSource = television.getSource();
        oldMusicOn = musicPlayer.isOn();
        oldMusicVolume = musicPlayer.getVolume();
        oldPlaylist = musicPlayer.getPlaylist();
        oldTemp = thermostat.getTemp();

        light.dim(80);
        television.turnOff();
        musicPlayer.stop();
        thermostat.setTemp(23);
    }

    @Override
    public void undo() {
        if (oldLightOn) {
            light.dim(oldBrightness);
        } else {
            light.turnOff();
        }

        if (oldTvOn) {
            television.setSource(oldTvSource);
        } else {
            television.turnOff();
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
        return "Study Mode";
    }
}
