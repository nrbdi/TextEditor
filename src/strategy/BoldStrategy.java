public class BoldStrategy implements TextFormatStrategy {
    public String apply(String text) {
        return "<b>" + text + "</b>";
    }

    public String getFormatType() {
        return "BOLD";
    }

    public boolean canApply(String text) {
        return text != null && !text.isEmpty() && !text.contains("<b>");
    }

    public String removeFormat(String text) {
        return text.replace("<b>", "").replace("</b>", "");
    }
}

