package command;

public interface Command {
    void execute();
    void undo();
    String getCommandName();
    long getTimestamp();
}
