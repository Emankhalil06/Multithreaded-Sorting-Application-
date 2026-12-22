public class MergeThread extends Thread {

    private final int[] left;
    private final int[] right;

    private int[] mergedArray;

    // Constructor
    public MergeThread(int[] left, int[] right) {
        this.left = left;
        this.right = right;
    }

    // Merge operation
    @Override
    public void run() {

        mergedArray = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements from both arrays
        while (i < left.length && j < right.length) {

            if (left[i] <= right[j]) {
                mergedArray[k] = left[i];
                i++;
            } else {
                mergedArray[k] = right[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from left array
        while (i < left.length) {
            mergedArray[k] = left[i];
            i++;
            k++;
        }

        // Copy remaining elements from right array
        while (j < right.length) {
            mergedArray[k] = right[j];
            j++;
            k++;
        }
    }

    // Return the merged array
    public int[] getMergedArray() {
        return mergedArray;
    }
}
