import java.util.Arrays;

public class IntegrationTest {

    public static void main(String[] args)
            throws InterruptedException {

        // Prepare input
        DataPrep prep = new DataPrep();

        int[][] parts = prep.prepare("8, 3, 6, 2, 9, 1");

        // Create sorting threads
        SortThread sort1 = new SortThread(parts[0]);
        SortThread sort2 = new SortThread(parts[1]);

        // Start sorting threads
        sort1.start();
        sort2.start();

        // Wait for both sorting threads
        sort1.join();
        sort2.join();

        // Get sorted arrays
        int[] left = sort1.getSortedArray();
        int[] right = sort2.getSortedArray();

        // Create Merge Thread
        MergeThread merge = new MergeThread(left, right);

        // Start merging
        merge.start();

        // Wait for merging to finish
        merge.join();

        // Get final result
        int[] result = merge.getMergedArray();

        // Display results
        System.out.println("Sorted Left: "
                + Arrays.toString(left));

        System.out.println("Sorted Right: "
                + Arrays.toString(right));

        System.out.println("Final Merged Array: "
                + Arrays.toString(result));
    }
}
