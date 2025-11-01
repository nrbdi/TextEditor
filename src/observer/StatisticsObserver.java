public class StatisticsObserver implements EditorObserver {
    private int edits;
    private int formats;
    private java.util.Map<String, Integer> formatCount;
    private boolean active;
    private String name;

    public StatisticsObserver() {
        this.edits = 0;
        this.formats = 0;
        this.formatCount = new java.util.HashMap<>();
        this.active = true;
        this.name = "Statistics";
    }

    public void update(EditorEvent event) {
        if (!active) return;

        if (event.getEventType().equals("TEXT_CHANGED")) {
            edits++;
        } else if (event.getEventType().equals("FORMAT_APPLIED")) {
            formats++;
            String fmt = event.getFormat();
            formatCount.put(fmt, formatCount.getOrDefault(fmt, 0) + 1);
        }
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

    public void showStats() {
        System.out.println("\n=== Statistics ===");
        System.out.println("Total edits: " + edits);
        System.out.println("Format changes: " + formats);
        System.out.println("Formats used:");
        for (java.util.Map.Entry<String, Integer> entry : formatCount.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    public void reset() {
        edits = 0;
        formats = 0;
        formatCount.clear();
        System.out.println("[" + name + "] stats reset");
    }
}