package facade;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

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
import observer.LogPanel;
import observer.Subject;

public class SmartHomeAssistant {
    private final Light light;
    private final Curtain curtain;
    private final Television television;
    private final MusicPlayer musicPlayer;
    private final Thermostat thermostat;

    private final Subject eventManager;
    private final LogPanel logPanel;

    private final Map<String, Supplier<ModeCommand>> modes;
    private final Deque<ModeCommand> undoStack;

    public SmartHomeAssistant() {
        eventManager = new DeviceEventManager();

        light = new Light(eventManager);
        curtain = new Curtain(eventManager);
        television = new Television(eventManager);
        musicPlayer = new MusicPlayer(eventManager);
        thermostat = new Thermostat(eventManager);

        logPanel = new LogPanel();
        eventManager.subscribe(logPanel);

        modes = new HashMap<String, Supplier<ModeCommand>>();
        modes.put("film", () -> new FilmModeCommand(light, curtain, television, musicPlayer));
        modes.put("date", () -> new DateModeCommand(light, curtain, musicPlayer, thermostat));
        modes.put("party", () -> new PartyModeCommand(light, musicPlayer, thermostat));
        modes.put("study", () -> new StudyModeCommand(light, television, musicPlayer, thermostat));

        undoStack = new ArrayDeque<ModeCommand>();
    }

    public void activateMode(String name) {
        Supplier<ModeCommand> factory = modes.get(name);

        if (factory == null) {
            System.out.println(Colors.RED + "[Assistant] Unknown mode: " + name + Colors.RESET);
            return;
        }

        ModeCommand cmd = factory.get();

        // If the same mode is already active, do not add it to the stack again.
        if (!undoStack.isEmpty() && undoStack.peek().getModeName().equalsIgnoreCase(cmd.getModeName())) {
            System.out.println(
                Colors.YELLOW + "\n[Assistant] "
                + cmd.getModeName()
                + " mode is already active. Not added again."
                + Colors.RESET
            );
            return;
        }

        System.out.println(Colors.YELLOW + "\n[Assistant] Activating " + cmd.getModeName() + "..." + Colors.RESET);

        cmd.execute();
        undoStack.push(cmd);

        System.out.println(
            Colors.GREEN + "\n[Assistant] Current Mode: "
            + cmd.getModeName()
            + Colors.RESET
        );
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println(Colors.YELLOW + "\n[Assistant] Nothing to undo." + Colors.RESET);
            return;
        }

        ModeCommand cmd = undoStack.pop();

        System.out.println(Colors.YELLOW + "\n[Assistant] Undoing " + cmd.getModeName() + "..." + Colors.RESET);

        cmd.undo();

        if (!undoStack.isEmpty()) {
            ModeCommand currentCmd = undoStack.peek();

            System.out.println(
                Colors.GREEN + "\n[Assistant] Current Mode: "
                + currentCmd.getModeName()
                + Colors.RESET
            );
        } else {
            System.out.println(Colors.GREEN + "\n[Assistant] Current Mode: Default / No active mode" + Colors.RESET);
        }
    }

    // --- Individual device controls (work even while a mode is active) ---

    public void setLight(int level) {
        System.out.println("\n[Assistant] Setting light to " + level + "%...");
        light.dim(level);
    }

    public void turnLightOff() {
        System.out.println("\n[Assistant] Turning light off...");
        light.turnOff();
    }

    public void openCurtain() {
        System.out.println("\n[Assistant] Opening curtain...");
        curtain.open();
    }

    public void closeCurtain() {
        System.out.println("\n[Assistant] Closing curtain...");
        curtain.close();
    }

    public void turnTvOn() {
        System.out.println("\n[Assistant] Turning TV on...");
        television.turnOn();
    }

    public void turnTvOff() {
        System.out.println("\n[Assistant] Turning TV off...");
        television.turnOff();
    }

    public void playMusic(String playlist) {
        System.out.println("\n[Assistant] Playing music: " + playlist + "...");
        musicPlayer.play(playlist);
    }

    public void stopMusic() {
        System.out.println("\n[Assistant] Stopping music...");
        musicPlayer.stop();
    }

    public void setTemperature(int temperature) {
        System.out.println("\n[Assistant] Setting temperature to " + temperature + "\u00B0C...");
        thermostat.setTemp(temperature);
    }

    public void viewEventLogs() {
        logPanel.printLogs();
    }

    public List<String> getEventLogs() {
        return logPanel.getEventLogs();
    }

    public void printStatus() {
        System.out.println(Colors.BLUE + "\n--- Current Device Status ---" + Colors.RESET);
        System.out.println(light.getStatus());
        System.out.println(curtain.getStatus());
        System.out.println(television.getStatus());
        System.out.println(musicPlayer.getStatus());
        System.out.println(thermostat.getStatus());
        System.out.println("------------------------------");
    }

    private static final class Colors {
        private static final String RESET = "\u001B[0m";
        private static final String RED = "\u001B[31m";
        private static final String GREEN = "\u001B[32m";
        private static final String YELLOW = "\u001B[33m";
        private static final String BLUE = "\u001B[34m";

        private Colors() {
        }
    }
}
