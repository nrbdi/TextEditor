public class LogObserver implements EditorObserver {
    private boolean active;
    private String name;
    private java.util.List<String> logs;

    public LogObserver() {
        this.active = true;
        this.name = "Logger";
        this.logs = new java.util.ArrayList<>();
    }

    public void update(EditorEvent event) {
        if (!active) return;

        String logMsg = "[Log] " + event.getEventType() +
                " - " + event.getFormat() +
                " at " + new java.util.Date(event.getTime());
        System.out.println(logMsg);
        logs.add(logMsg);
    }

    public String getObserverName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        System.out.println("[" + name + "] is now " + (active ? "active" : "inactive"));
    }

    public void printAllLogs() {
        System.out.println("\n=== All Logs ===");
        for (String log : logs) {
            System.out.println(log);
        }
    }

    public void clearLogs() {
        logs.clear();
        System.out.println("[" + name + "] logs cleared");
    }
}