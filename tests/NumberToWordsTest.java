import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class NumberToWordsTest {
    private static void check(int input, String... words) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(output)) {
            System.setOut(capture);
            NumberToWords.numberToWords(input);
        } finally {
            System.setOut(original);
        }
        String expected = String.join(System.lineSeparator(), words) + System.lineSeparator();
        if (!expected.equals(output.toString()))
            throw new AssertionError("Unexpected output for " + input + ": " + output);
    }

    public static void main(String[] args) {
        check(0, "Zero");
        check(10, "One", "Zero");
        check(101, "One", "Zero", "One");
        check(-1, "Invalid Value");
    }
}
