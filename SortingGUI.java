import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

public class SortingGUI extends JFrame implements ActionListener {

    JTextField inputField;
    JTextArea resultArea;
    JButton sortButton, clearButton;

    public SortingGUI() {
        setTitle("Multithreaded Sorting Application");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Input components
        add(new JLabel("Enter numbers (separated by space or comma):"));
        inputField = new JTextField(35);
        add(inputField);

        // Buttons
        sortButton = new JButton("Sort");
        clearButton = new JButton("Clear");
        sortButton.addActionListener(this);
        clearButton.addActionListener(this);
        add(sortButton);
        add(clearButton);

        // Output area
        resultArea = new JTextArea(12, 36);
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
            try {
                DataPrep prep = new DataPrep();
                int[][] parts = prep.prepare(inputField.getText());

                // Save original array before sorting
                int[] original = new int[parts[0].length + parts[1].length];
                int index = 0;
                for (int i = 0; i < parts[0].length; i++) {
                    original[index++] = parts[0][i];
                }
                for (int i = 0; i < parts[1].length; i++) {
                    original[index++] = parts[1][i];
                }

                // Start sorting threads
                SortThread sort1 = new SortThread(parts[0]);
                SortThread sort2 = new SortThread(parts[1]);

                sort1.start();
                sort2.start();

                sort1.join();
                sort2.join();

                int[] left = sort1.getSortedArray();
                int[] right = sort2.getSortedArray();

                // Start merge thread
                MergeThread merge = new MergeThread(left, right);
                merge.start();
                merge.join();

                int[] finalArray = merge.getMergedArray();

                // Show output
                String output = "Original Array: " + Arrays.toString(original) + "\n\n"
                        + "Sorted Left: " + Arrays.toString(left) + "\n"
                        + "Sorted Right: " + Arrays.toString(right) + "\n\n"
                        + "Final Merged Array: " + Arrays.toString(finalArray);

                resultArea.setText(output);

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (InterruptedException ex) {
                JOptionPane.showMessageDialog(this, "Sorting was interrupted.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new SortingGUI();
    }
}
