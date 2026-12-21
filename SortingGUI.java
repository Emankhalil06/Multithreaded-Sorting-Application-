
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

public class SortingGUI extends JFrame implements ActionListener {

    private JTextField inputField;
    private JTextArea resultArea;
    private JButton sortButton, clearButton;

    public SortingGUI() {

        setTitle("Multithreaded Sorting Application");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        add(new JLabel("Enter numbers (separated by space or comma):"));

        inputField = new JTextField(38);
        add(inputField);

        sortButton = new JButton("Sort");
        clearButton = new JButton("Clear");

        sortButton.addActionListener(this);
        clearButton.addActionListener(this);

        add(sortButton);
        add(clearButton);

        resultArea = new JTextArea(14, 40);
        resultArea.setEditable(false);

        add(new JScrollPane(resultArea));

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearButton) {
            inputField.setText("");
            resultArea.setText("");
            return;
        }

        if (e.getSource() == sortButton) {

            sortButton.setEnabled(false);
            clearButton.setEnabled(false);

            resultArea.setText("Processing...");

            SwingWorker<String, Void> worker =
                    new SwingWorker<String, Void>() {

                @Override
                protected String doInBackground() throws Exception {

                    DataPrep prep = new DataPrep();

                    int[][] parts = prep.prepare(inputField.getText());

                    // Save original array
                    int[] original =
                            new int[parts[0].length + parts[1].length];

                    int index = 0;

                    for (int value : parts[0]) {
                        original[index++] = value;
                    }

                    for (int value : parts[1]) {
                        original[index++] = value;
                    }

                    // Create sorting threads
                    SortThread sort1 = new SortThread(parts[0]);
                    SortThread sort2 = new SortThread(parts[1]);

                    sort1.start();
                    sort2.start();

                    sort1.join();
                    sort2.join();

                    int[] left = sort1.getSortedArray();
                    int[] right = sort2.getSortedArray();

                    // Create merge thread
                    MergeThread merge = new MergeThread(left, right);

                    merge.start();
                    merge.join();

                    int[] finalArray = merge.getMergedArray();

                    return "Original Array: "
                            + Arrays.toString(original) + "\n\n"
                            + "Sorted Left: "
                            + Arrays.toString(left) + "\n"
                            + "Sorted Right: "
                            + Arrays.toString(right) + "\n\n"
                            + "Final Merged Array: "
                            + Arrays.toString(finalArray);
                }

                @Override
                protected void done() {

                    try {
                        resultArea.setText(get());

                    } catch (InterruptedException ex) {

                        Thread.currentThread().interrupt();

                        resultArea.setText("Operation was interrupted.");

                    } catch (ExecutionException ex) {

                        Throwable cause = ex.getCause();

                        if (cause instanceof IllegalArgumentException) {
                            JOptionPane.showMessageDialog(
                                    SortingGUI.this,
                                    cause.getMessage(),
                                    "Input Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                    SortingGUI.this,
                                    "An unexpected error occurred.",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }

                        resultArea.setText("");

                    } finally {

                        sortButton.setEnabled(true);
                        clearButton.setEnabled(true);
                    }
                }
            };

            worker.execute();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new SortingGUI());
    }
}
