public class EditorEvent {
    private String eventType;
    private String textContent;
    private String format;
    private long time;

    public EditorEvent(String eventType, String textContent, String format) {
        this.eventType = eventType;
        this.textContent = textContent;
        this.format = format;
        this.time = System.currentTimeMillis();
    }

    public String getEventType() {
        return eventType;
    }

    public String getTextContent() {
        return textContent;
    }

    public String getFormat() {
        return format;
    }

    public long getTime() {
        return time;
    }
}
