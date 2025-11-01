package command;

public class TextChangeCommand implements Command {
    private TextEditor ed;
    private String newText;
    private String prev;
    private long timestamp;

    public TextChangeCommand(TextEditor ed, String newText) {
        this.ed = ed;
        this.newText = newText;
        this.prev = ed.getContent();
        this.timestamp = System.currentTimeMillis();
    }

    public void execute() {
        ed.setContent(newText);
        ed.notifyAllObservers(new EditorEvent("TEXT_CHANGED", newText, "NONE"));
    }

    public void undo() {
        ed.setContent(prev);
        ed.notifyAllObservers(new EditorEvent("TEXT_UNDONE", prev, "NONE"));
    }

    public String getCommandName() {
        return "Text Change";
    }

    public long getTimestamp() {
        return timestamp;
    }
}