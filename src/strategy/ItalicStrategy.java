public class ItalicStrategy implements TextFormatStrategy {
    public String apply(String text) {
        return "<i>" + text + "</i>";
    }

    public String getFormatType() {
        return "ITALIC";
    }

    public boolean canApply(String text) {
        return text != null && !text.isEmpty() && !text.contains("<i>");
    }

    public String removeFormat(String text) {
        return text.replace("<i>", "").replace("</i>", "");
    }
}
