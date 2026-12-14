package smartcampus.Command;

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandInvoker {
    private final Deque<Command> history = new ArrayDeque<>();

    public boolean executeCommand(Command command) {
        System.out.println("\n[Invoker] Executing: " + command.getDescription());
        try {
            boolean ok = command.execute();
            if (ok) {
                history.push(command);
                System.out.println("[Invoker] Result: SUCCESS");
            } else {
                System.out.println("[Invoker] Result: REJECTED");
            }
            return ok;
        } catch (IllegalArgumentException | IllegalStateException ex) {
            // TODO [Member 4 / Member 5]: Route formatted error messages to View/Logger if needed
            System.out.println("[Invoker] Result: REJECTED -> " + ex.getMessage());
            return false;
        }
    }

    public boolean undoLast() {
        if (history.isEmpty()) {
            System.out.println("\n[Invoker] History is empty; nothing to undo.");
            return false;
        }
        Command last = history.pop();
        System.out.println("\n[Invoker] Undoing: " + last.getDescription());
        try {
            last.undo();
            System.out.println("[Invoker] Undo Result: SUCCESS");
            return true;
        } catch (IllegalStateException ex) {
            System.out.println("[Invoker] Undo Result: REJECTED -> " + ex.getMessage());
            return false;
        }
    }

    //size of history for testing purposes
    public void getHistorySize() {
        System.out.println("\n[Invoker] History size: " + history.size());
    }
}