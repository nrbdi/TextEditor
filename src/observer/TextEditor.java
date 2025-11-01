import command.Command;
import command.FormatCommand;
import command.TextChangeCommand;
import observer.EditorEvent;
import observer.EditorObserver;
import strategy.TextFormatStrategy;

public class TextEditor {
    private static TextEditor instance;
    private String content;
    private TextFormatStrategy currentFormat;
    private java.util.List<EditorObserver> observers;
    private History hist;

    private TextEditor() {
        this.content = "";
        this.observers = new java.util.ArrayList<>();
        this.hist = new History();
    }

    public static TextEditor getInstance() {
        if (instance == null) {
            instance = new TextEditor();
        }
        return instance;
    }

    public void addObserver(EditorObserver obs) {
        observers.add(obs);
        System.out.println("Observer added: " + obs.getObserverName());
    }

    public void removeObserver(EditorObserver obs) {
        observers.remove(obs);
        System.out.println("Observer removed: " + obs.getObserverName());
    }

    public void notifyAllObservers(EditorEvent evt) {
        for (EditorObserver obs : observers) {
            obs.update(evt);
        }
    }

    public void changeFormat(TextFormatStrategy fmt) {
        this.currentFormat = fmt;
        System.out.println("Format changed to: " + fmt.getFormatType());
    }

    public void format(String text) {
        if (currentFormat == null) {
            System.out.println("No format selected!");
            return;
        }
        Command cmd = new FormatCommand(this, currentFormat, text);
        hist.execute(cmd);
    }

    public void write(String text) {
        Command cmd = new TextChangeCommand(this, this.content + text);
        hist.execute(cmd);
    }

    public void setText(String text) {
        Command cmd = new TextChangeCommand(this, text);
        hist.execute(cmd);
    }

    public void undo() {
        hist.undo();
    }

    public void redo() {
        hist.redo();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String text) {
        this.content = text;
    }

    public void save() {
        System.out.println("\nDocument saved!");
        System.out.println("Content: " + content);
        notifyAllObservers(new EditorEvent("SAVED", content, "NONE"));
    }

    public void display() {
        System.out.println("\n--- Document Content ---");
        System.out.println(content);
        System.out.println("------------------------\n");
    }

    public void showHistory() {
        hist.showHistory();
    }

    public void clearAll() {
        content = "";
        hist.clearHistory();
        System.out.println("Editor cleared");
    }

    public int wordCount() {
        String clean = content.replaceAll("<[^>]*>", "");
        String[] words = clean.trim().split("\\s+");
        return words.length > 0 && !words[0].isEmpty() ? words.length : 0;
    }

    public void listObservers() {
        System.out.println("\n=== Active Observers ===");
        for (EditorObserver obs : observers) {
            System.out.println(obs.getObserverName() + " - " +
                    (obs.isActive() ? "Active" : "Inactive"));
        }
    }
}
