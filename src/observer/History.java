import command.Command;

public class History {
    private java.util.Stack<Command> undoStack;
    private java.util.Stack<Command> redoStack;

    public History() {
        undoStack = new java.util.Stack<>();
        redoStack = new java.util.Stack<>();
    }

    public void execute(Command cmd) {
        cmd.execute();
        undoStack.push(cmd);
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            Command cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
        } else {
            System.out.println("Nothing to undo");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            cmd.execute();
            undoStack.push(cmd);
        } else {
            System.out.println("Nothing to redo");
        }
    }

    public void showHistory() {
        System.out.println("\ncommand.Command History");
        System.out.println("Undo stack size: " + undoStack.size());
        System.out.println("Redo stack size: " + redoStack.size());
        if (!undoStack.isEmpty()) {
            System.out.println("Recent commands:");
            int count = 0;
            for (int i = undoStack.size() - 1; i >= 0 && count < 5; i--, count++) {
                Command cmd = undoStack.get(i);
                System.out.println("  " + cmd.getCommandName());
            }
        }
    }

    public void clearHistory() {
        undoStack.clear();
        redoStack.clear();
        System.out.println("History cleared");
    }
}
