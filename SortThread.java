
public class SortThread extends Thread {

    private final int[] array;

    public SortThread(int[] array) {
        this.array = array;
    }

    @Override
    public void run() {
        insertionSort();
    }

    private void insertionSort() {
        for (int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }

            array[j + 1] = key;
        }
    }

    public int[] getSortedArray() {
        return array;
    }
}
