public class HeadingStrategy implements TextFormatStrategy {
    private int level;

    public HeadingStrategy(int level) {
        this.level = level;
    }

    public String apply(String text) {
        return "<h" + level + ">" + text + "</h" + level + ">";
    }

    public String getFormatType() {
        return "HEADING" + level;
    }

    public boolean canApply(String text) {
        return text != null && !text.isEmpty();
    }

    public String removeFormat(String text) {
        String start = "<h" + level + ">";
        String end = "</h" + level + ">";
        return text.replace(start, "").replace(end, "");
    }
}

