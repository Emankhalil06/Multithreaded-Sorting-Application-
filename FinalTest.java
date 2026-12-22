import java.util.Arrays;

public class FinalTest {

    public static void main(String[] args) throws InterruptedException {

        // Different test cases to check the program
        String[] testInputs = {
            "8, 3, 6, 2, 9, 1",    // Even count of elements (6 items)
            "15 4 22 9 1",         // Odd count of elements with spaces (5 items)
            "-5, 0, 12, -1, 4",    // Negative numbers and zero
            "7",                   // Single element
            "",                    // Empty input
            "10, abc, 5"  ,         // Invalid input (letters)
             "5, 2, 5, 1, 2"  // Duplicate numbers
        };

        for (int i = 0; i < testInputs.length; i++) {
            System.out.println("--- Test " + (i + 1) + ": [" + testInputs[i] + "] ---");

            try {
                DataPrep prep = new DataPrep();
                int[][] parts = prep.prepare(testInputs[i]);

                SortThread sort1 = new SortThread(parts[0]);
                SortThread sort2 = new SortThread(parts[1]);

                sort1.start();
                sort2.start();

                sort1.join();
                sort2.join();

                int[] left = sort1.getSortedArray();
                int[] right = sort2.getSortedArray();

                MergeThread merge = new MergeThread(left, right);
                merge.start();
                merge.join();

                int[] result = merge.getMergedArray();

                System.out.println("Sorted Left: " + Arrays.toString(left));
                System.out.println("Sorted Right: " + Arrays.toString(right));
                System.out.println("Final Merged Array: " + Arrays.toString(result));

            } catch (IllegalArgumentException e) {
                System.out.println("Error message: " + e.getMessage());
            }

            System.out.println();
        }
    }
}

