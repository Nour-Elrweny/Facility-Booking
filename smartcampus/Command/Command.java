package smartcampus.Command;

public interface Command {
    boolean execute();
    void undo();
    String getDescription();
}