package utils;

import java.util.ArrayList;
import java.util.List;

public class HistoryCommand {
    private static class Command {
        String description;
        Runnable undoAction;

        Command(String description, Runnable undoAction) {
            this.undoAction = undoAction;
        }
    }

    private final List<Command> history;
    private static final int MAX_HISTORY = 50;

    public HistoryCommand() {
        this.history = new ArrayList<>();
    }
    
    public void recordCommand(String description, Runnable undoAction) {
        history.add(new Command(description, undoAction));
        if (history.size() > MAX_HISTORY) {
            history.remove(0);
        }
    }

    public boolean undo() {
        if (!history.isEmpty()) {
            Command cmd = history.remove(history.size() - 1);
            cmd.undoAction.run();
            return true;
        }
        return false;
    }
}
