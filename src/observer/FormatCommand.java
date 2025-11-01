package command;

import observer.TextEditor;
import strategy.TextFormatStrategy;

public class FormatCommand implements Command {
    private TextEditor ed;
    private TextFormatStrategy strat;
    private String selected;
    private String prev;
    private long timestamp;

    public FormatCommand(TextEditor ed, TextFormatStrategy strat, String selected) {
        this.ed = ed;
        this.strat = strat;
        this.selected = selected;
        this.prev = ed.getContent();
        this.timestamp = System.currentTimeMillis();
    }

    public void execute() {
        if (strat.canApply(selected)) {
            String formatted = strat.apply(selected);
            String newContent = ed.getContent().replace(selected, formatted);
            ed.setContent(newContent);
            ed.notifyAllObservers(new EditorEvent("FORMAT_APPLIED", newContent, strat.getFormatType()));
        } else {
            System.out.println("Cannot apply " + strat.getFormatType() + " to this text");
        }
    }

    public void undo() {
        ed.setContent(prev);
        ed.notifyAllObservers(new EditorEvent("FORMAT_UNDONE", prev, strat.getFormatType()));
    }

    public String getCommandName() {
        return "Format: " + strat.getFormatType();
    }

    public long getTimestamp() {
        return timestamp;
    }
}