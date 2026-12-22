import java.util.Arrays;

/**
 * Automated tests for the input part (DataPrep) and the full pipeline.
 * Each valid case runs: DataPrep -> SortThread x2 -> MergeThread,
 * then compares the final array with the expected sorted array.
 * Each invalid case must throw IllegalArgumentException with the expected message.
 */
public class InputValidationTest {

    private static int passed = 0;
    private static int failed = 0;

    private static final String EMPTY_MSG = "Input is empty.";
    private static final String INTEGERS_MSG = "Please enter integers only.";

    public static void main(String[] args) throws Exception {

        System.out.println("=== Valid inputs (final result must be sorted) ===");
        valid("8, 3, 6, 2, 9, 1",      new int[]{1, 2, 3, 6, 8, 9});      // even count
        valid("15 4 22 9 1",           new int[]{1, 4, 9, 15, 22});       // odd count, spaces
        valid("-5, 0, 12, -1, 4",      new int[]{-5, -1, 0, 4, 12});      // negatives and zero
        valid("7",                     new int[]{7});                     // single element
        valid("5, 2, 5, 1, 2",         new int[]{1, 2, 2, 5, 5});         // duplicates
        valid("  3   1,2  ",           new int[]{1, 2, 3});               // extra spaces
        valid("3, 1, 2,",              new int[]{1, 2, 3});               // trailing comma
        valid("2147483647 -2147483648", new int[]{-2147483648, 2147483647}); // int limits
        valid("1 2 3 4 5 6 7 8",       new int[]{1, 2, 3, 4, 5, 6, 7, 8}); // already sorted
        valid("8 7 6 5 4 3 2 1",       new int[]{1, 2, 3, 4, 5, 6, 7, 8}); // reverse order

        System.out.println();
        System.out.println("=== Invalid inputs (must be rejected with a clear message) ===");
        invalid(null,            EMPTY_MSG);       // null
        invalid("",              EMPTY_MSG);       // empty
        invalid("   ",           EMPTY_MSG);       // spaces only
        invalid("10, abc, 5",    INTEGERS_MSG);    // letters
        invalid("5 = 3",         INTEGERS_MSG);    // symbol
        invalid("3.5 2",         INTEGERS_MSG);    // decimal number
        invalid("99999999999",   INTEGERS_MSG);    // too large for int
        invalid(",1,2",          INTEGERS_MSG);    // leading comma

        System.out.println();
        System.out.println("Passed: " + passed + " | Failed: " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    // Runs the whole pipeline and checks the final merged array
    private static void valid(String input, int[] expected) throws Exception {
        String label = "\"" + input + "\"";
        try {
            int[][] parts = new DataPrep().prepare(input);

            SortThread sort1 = new SortThread(parts[0]);
            SortThread sort2 = new SortThread(parts[1]);
            sort1.start();
            sort2.start();
            sort1.join();
            sort2.join();

            MergeThread merge = new MergeThread(sort1.getSortedArray(), sort2.getSortedArray());
            merge.start();
            merge.join();

            int[] actual = merge.getMergedArray();
            if (Arrays.equals(actual, expected)) {
                pass(label);
            } else {
                fail(label, "expected " + Arrays.toString(expected) + " but got " + Arrays.toString(actual));
            }
        } catch (Exception e) {
            fail(label, "unexpected exception: " + e);
        }
    }

    // Checks that the input is rejected with the expected message
    private static void invalid(String input, String expectedMessage) throws Exception {
        String label = (input == null) ? "null" : "\"" + input + "\"";
        try {
            new DataPrep().prepare(input);
            fail(label, "should have been rejected, but it was accepted");
        } catch (IllegalArgumentException e) {
            if (expectedMessage.equals(e.getMessage())) {
                pass(label);
            } else {
                fail(label, "wrong message: " + e.getMessage());
            }
        }
    }

    private static void pass(String label) {
        passed++;
        System.out.println("PASS  " + label);
    }

    private static void fail(String label, String reason) {
        failed++;
        System.out.println("FAIL  " + label + " -> " + reason);
    }
}