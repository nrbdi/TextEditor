public interface EditorObserver {
    void update(EditorEvent event);
    String getObserverName();
    boolean isActive();
    void setActive(boolean active);
}
