import java.util.Arrays;

public class DataPrep {
    private String[] tokens;     // the pieces of the input text
    private int[] list;          // the full collection of integers
    private int[] left, right;   // the two sections after division
    private String error;        // holds an error message if the input is invalid

    // Thread 1: validates the input text
    private class ValidateThread extends Thread {
        private final String text;

        ValidateThread(String text) {
            this.text = text;
        }

        @Override
        public void run() {
            // Reject empty input
            if (text == null || text.trim().isEmpty()) {
                error = "Input is empty.";
                return;
            }

            // Split by spaces or commas
            String[] parts = text.trim().split("[\\s,]+");

            // Check that every piece is an integer
            for (String p : parts) {
                try {
                    Integer.parseInt(p);
                } catch (NumberFormatException e) {
                    error = "Please enter integers only.";
                    return;
                }
            }
            tokens = parts;
        }
    }

    // Thread 2: builds and fills the initial array
    private class InputThread extends Thread {
        @Override
        public void run() {
            list = new int[tokens.length];
            for (int i = 0; i < tokens.length; i++) {
                list[i] = Integer.parseInt(tokens[i]);
            }
        }
    }

    // Thread 3: divides the collection into two equal sections
    private class DivideThread extends Thread {
        @Override
        public void run() {
            // If the size is odd, the first section gets the extra element
            int mid = (list.length + 1) / 2;
            left = Arrays.copyOfRange(list, 0, mid);
            right = Arrays.copyOfRange(list, mid, list.length);
        }
    }

    // Called by the rest of the team: returns {left, right}
    public int[][] prepare(String text) throws InterruptedException {
        error = null;

        // Validate, then wait for it to finish
        ValidateThread t1 = new ValidateThread(text);
        t1.start();
        t1.join();

        // Stop if the input was invalid; the GUI shows the message
        if (error != null) {
            throw new IllegalArgumentException(error);
        }

        // Build and fill the array, then wait
        InputThread t2 = new InputThread();
        t2.start();
        t2.join();

        // Divide into two sections, then wait
        DivideThread t3 = new DivideThread();
        t3.start();
        t3.join();

        return new int[][]{left, right};
    }
}