
import java.util.Arrays;

public class IntegrationTest {

    public static void main(String[] args)
            throws InterruptedException {

        DataPrep prep = new DataPrep();

        int[][] parts = prep.prepare("8, 3, 6, 2, 9, 1");

        SortThread sort1 = new SortThread(parts[0]);
        SortThread sort2 = new SortThread(parts[1]);

        sort1.start();
        sort2.start();

        sort1.join();
        sort2.join();

        System.out.println("Sorted Left: "
                + Arrays.toString(sort1.getSortedArray()));

        System.out.println("Sorted Right: "
                + Arrays.toString(sort2.getSortedArray()));
    }
}
