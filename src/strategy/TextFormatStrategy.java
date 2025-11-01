import java.util.Scanner;

interface TextFormatStrategy {
    String apply(String text);
    String getFormatType();
    boolean canApply(String text);
    String removeFormat(String text);
}
