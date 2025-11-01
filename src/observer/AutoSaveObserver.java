public class AutoSaveObserver implements EditorObserver {
    private long lastSaved;
    private final long INTERVAL = 5000;
    private boolean active;
    private String name;

    public AutoSaveObserver() {
        this.lastSaved = System.currentTimeMillis();
        this.active = true;
        this.name = "AutoSave";
    }

    public void update(EditorEvent event) {
        if (!active) return;

        long now = System.currentTimeMillis();
        if (now - lastSaved >= INTERVAL) {
            System.out.println("[" + name + "] saved at " + new java.util.Date());
            lastSaved = now;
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
}