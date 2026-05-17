package commands;

import devices.Curtain;
import devices.Light;
import devices.MusicPlayer;
import devices.Television;

public class FilmModeCommand implements ModeCommand {
    private final Light light;
    private final Curtain curtain;
    private final Television television;
    private final MusicPlayer musicPlayer;

    private int oldBrightness;
    private boolean oldLightOn;
    private boolean oldCurtainOpen;
    private boolean oldTvOn;
    private String oldTvSource;
    private boolean oldMusicOn;
    private int oldMusicVolume;
    private String oldPlaylist;

    public FilmModeCommand(Light light, Curtain curtain, Television television, MusicPlayer musicPlayer) {
        this.light = light;
        this.curtain = curtain;
        this.television = television;
        this.musicPlayer = musicPlayer;
    }

    @Override
    public void execute() {
        oldBrightness = light.getBrightness();
        oldLightOn = light.isOn();
        oldCurtainOpen = curtain.isOpen();
        oldTvOn = television.isOn();
        oldTvSource = television.getSource();
        oldMusicOn = musicPlayer.isOn();
        oldMusicVolume = musicPlayer.getVolume();
        oldPlaylist = musicPlayer.getPlaylist();

        light.dim(20);
        curtain.close();
        television.setSource("Netflix");
        musicPlayer.play("Movie Soundtrack");
        musicPlayer.setVolume(80);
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
    }

    @Override
    public String getModeName() {
        return "Film Mode";
    }
}
