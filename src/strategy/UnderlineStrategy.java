public class UnderlineStrategy implements TextFormatStrategy {
    public String apply(String text) {
        return text.replaceAll(".", "$0\u0332");
    }

    public String getFormatType() {
        return "UNDERLINE";
    }

    public boolean canApply(String text) {
        return text != null && !text.isEmpty() && !text.contains("\u0332");
    }

    public String removeFormat(String text) {
        return text.replaceAll("\u0332", "");
    }
}