package facade;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import commands.DateModeCommand;
import commands.FilmModeCommand;
import commands.ModeCommand;
import commands.PartyModeCommand;
import commands.StudyModeCommand;
import devices.Curtain;
import devices.Light;
import devices.MusicPlayer;
import devices.Television;
import devices.Thermostat;
import observer.DeviceEventManager;
import observer.EnergyMonitor;
import observer.LogPanel;

public class SmartHomeAssistant {
    private final Light light;
    private final Curtain curtain;
    private final Television television;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    private final DeviceEventManager eventManager;
    private final LogPanel logPanel;
    private final EnergyMonitor energyMonitor;

    private final Map<String, ModeCommand> modes;
    private final Deque<ModeCommand> undoStack;

    public SmartHomeAssistant() {
        eventManager = new DeviceEventManager();

        light = new Light(eventManager);
        curtain = new Curtain(eventManager);
        television = new Television(eventManager);
        musicPlayer = new MusicPlayer(eventManager);
        thermostat = new Thermostat(eventManager);

        logPanel = new LogPanel();
        energyMonitor = new EnergyMonitor(light, television, musicPlayer, thermostat);

        eventManager.subscribe(logPanel);
        eventManager.subscribe(energyMonitor);

        modes = new HashMap<String, ModeCommand>();
        modes.put("film", new FilmModeCommand(light, curtain, television, musicPlayer));
        modes.put("date", new DateModeCommand(light, curtain, musicPlayer, thermostat));
        modes.put("party", new PartyModeCommand(light, musicPlayer, thermostat));
        modes.put("study", new StudyModeCommand(light, television, musicPlayer, thermostat));

        undoStack = new ArrayDeque<ModeCommand>();
    }

    public void activateMode(String name) {
        ModeCommand cmd = modes.get(name);
        if (cmd == null) {
            System.out.println("[Assistant] Unknown mode: " + name);
            return;
        }
        System.out.println("\n[Assistant] Activating " + cmd.getModeName() + "...");
        cmd.execute();
        undoStack.push(cmd);
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("\n[Assistant] Nothing to undo.");
            return;
        }
        ModeCommand cmd = undoStack.pop();
        System.out.println("\n[Assistant] Undoing " + cmd.getModeName() + "...");
        cmd.undo();
    }

    public void printStatus() {
        System.out.println("\n--- Current Device Status ---");
        System.out.println(light.getStatus());
        System.out.println(curtain.getStatus());
        System.out.println(television.getStatus());
        System.out.println(musicPlayer.getStatus());
        System.out.println(thermostat.getStatus());
        System.out.println("------------------------------");
    }
}
