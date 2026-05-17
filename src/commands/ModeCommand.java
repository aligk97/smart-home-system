package commands;

public interface ModeCommand {
    void execute();

    void undo();

    String getModeName();
}
