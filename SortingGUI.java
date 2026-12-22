
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

public class SortingGUI extends JFrame implements ActionListener {

    // ===== Colors =====
    private final Color BG = new Color(13, 18, 30);
    private final Color PANEL = new Color(23, 31, 48);
    private final Color PANEL_LIGHT = new Color(30, 41, 61);
    private final Color BLUE = new Color(59, 130, 246);
    private final Color TEXT = new Color(235, 241, 250);
    private final Color MUTED = new Color(148, 163, 184);
    private final Color GREEN = new Color(34, 197, 142);
    private final Color BORDER = new Color(48, 61, 82);

    // ===== Components =====
    private JTextField inputField;
    private JTextArea originalArea;
    private JTextArea leftArea;
    private JTextArea rightArea;
    private JTextArea finalArea;

    private JButton sortButton;
    private JButton clearButton;

    private JLabel statusLabel;
    private JLabel inputStatus;
    private JLabel divideStatus;
    private JLabel sortStatus;
    private JLabel mergeStatus;

    public SortingGUI() {

        setTitle("Multithreaded Sorting Application");
        setSize(1000, 760);
        setMinimumSize(new Dimension(800, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG);

        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createMainContent(), BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);

        setContentPane(root);
        setVisible(true);
    }

    // ===== Header =====
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(new EmptyBorder(22, 30, 22, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("MULTITHREADED SORTING");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Parallel processing  |  Divide, Sort & Merge"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        JLabel badge = new JLabel(" JAVA  |  MULTITHREADING ");
        badge.setFont(new Font("Arial", Font.BOLD, 11));
        badge.setForeground(GREEN);
        badge.setBorder(new CompoundBorder(
            new LineBorder(new Color(34, 100, 90), 1, true),
            new EmptyBorder(9, 12, 9, 12)
        ));

        header.add(titlePanel, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        return header;
    }

    // ===== Main Content =====
    private JPanel createMainContent() {

        JPanel main = new JPanel();
        main.setBackground(BG);
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBorder(new EmptyBorder(22, 28, 20, 28));

        main.add(createInputPanel());
        main.add(Box.createVerticalStrut(18));
        main.add(createPipelinePanel());
        main.add(Box.createVerticalStrut(20));
        main.add(createResultsPanel());

        return main;
    }

    // ===== Input Section =====
    private JPanel createInputPanel() {

        JPanel card = createCard();
        card.setLayout(new BorderLayout(12, 14));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(18, 20, 18, 20)
        ));

        JLabel heading = createHeading("Input Data");
        JLabel description = new JLabel(
            "Enter integers separated by commas or spaces."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 12));
        description.setForeground(MUTED);

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        labels.add(heading);
        labels.add(Box.createVerticalStrut(5));
        labels.add(description);

        inputField = new JTextField();
        inputField.setFont(new Font("Consolas", Font.PLAIN, 15));
        inputField.setForeground(TEXT);
        inputField.setCaretColor(TEXT);
        inputField.setBackground(BG);
        inputField.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(11, 12, 11, 12)
        ));

        sortButton = createButton("▶  Sort", BLUE);
        clearButton = createButton("Clear", PANEL_LIGHT);

        sortButton.addActionListener(this);
        clearButton.addActionListener(this);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.add(clearButton);
        buttons.add(sortButton);

        JPanel bottom = new JPanel(new BorderLayout(10, 0));
        bottom.setOpaque(false);
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.EAST);

        card.add(labels, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        return card;
    }

    // ===== Processing Pipeline =====
    private JPanel createPipelinePanel() {

        JPanel card = createCard();
        card.setLayout(new BorderLayout(0, 14));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(16, 20, 16, 20)
        ));

        card.add(createHeading("Processing Pipeline"), BorderLayout.NORTH);

        JPanel stages = new JPanel(new GridLayout(1, 4, 12, 0));
        stages.setOpaque(false);

        inputStatus = createStageLabel("01  INPUT", "Waiting");
        divideStatus = createStageLabel("02  DIVIDE", "Waiting");
        sortStatus = createStageLabel("03  SORT", "Waiting");
        mergeStatus = createStageLabel("04  MERGE", "Waiting");

        stages.add(createStageCard(inputStatus));
        stages.add(createStageCard(divideStatus));
        stages.add(createStageCard(sortStatus));
        stages.add(createStageCard(mergeStatus));

        card.add(stages, BorderLayout.CENTER);

        return card;
    }

    private JLabel createStageLabel(String title, String state) {

        JLabel label = new JLabel(
            "<html><b>" + title + "</b><br><br>" + state + "</html>"
        );

        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(MUTED);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        return label;
    }

    private JPanel createStageCard(JLabel label) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PANEL_LIGHT);
        panel.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(12, 5, 12, 5)
        ));

        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private void updateStage(JLabel label, String title, String state) {

        label.setText(
            "<html><b>" + title + "</b><br><br>" + state + "</html>"
        );

        label.setForeground(
            state.equals("Completed") ? GREEN :
            state.equals("Running...") ? BLUE : MUTED
        );
    }

    private void resetPipeline() {
        updateStage(inputStatus, "01  INPUT", "Waiting");
        updateStage(divideStatus, "02  DIVIDE", "Waiting");
        updateStage(sortStatus, "03  SORT", "Waiting");
        updateStage(mergeStatus, "04  MERGE", "Waiting");
    }

    // ===== Results Section =====
    private JPanel createResultsPanel() {

        JPanel section = new JPanel(new BorderLayout(0, 12));
        section.setOpaque(false);

        section.add(createHeading("Sorting Results"), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 14, 14));
        grid.setOpaque(false);

        originalArea = createResultArea();
        leftArea = createResultArea();
        rightArea = createResultArea();
        finalArea = createResultArea();

        grid.add(createResultCard("Original Array", originalArea));
        grid.add(createResultCard("Sorted Left", leftArea));
        grid.add(createResultCard("Sorted Right", rightArea));
        grid.add(createResultCard("Final Merged Array", finalArea));

        section.add(grid, BorderLayout.CENTER);

        return section;
    }

    private JTextArea createResultArea() {

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setForeground(TEXT);
        area.setBackground(PANEL);
        area.setMargin(new Insets(10, 10, 10, 10));

        return area;
    }

    private JPanel createResultCard(String title, JTextArea area) {

        JPanel card = createCard();
        card.setLayout(new BorderLayout(0, 10));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(13, 15, 13, 15)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 13));
        heading.setForeground(BLUE);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(new LineBorder(BORDER, 1));

        card.add(heading, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);

        return card;
    }

    // ===== Footer =====
    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(PANEL);
        footer.setBorder(new EmptyBorder(12, 28, 12, 28));

        statusLabel = new JLabel("●  Ready | Waiting for input");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(MUTED);

        JLabel footerText = new JLabel("Java Multithreaded Sorting Project");
        footerText.setFont(new Font("Arial", Font.PLAIN, 11));
        footerText.setForeground(MUTED);

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(footerText, BorderLayout.EAST);

        return footer;
    }

    // ===== Design Helpers =====
    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL);
        return panel;
    }

    private JLabel createHeading(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setForeground(TEXT);

        return label;
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(new CompoundBorder(
            new LineBorder(BORDER, 1, true),
            new EmptyBorder(10, 17, 10, 17)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ===== Sorting Actions =====
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearButton) {

            inputField.setText("");

            originalArea.setText("");
            leftArea.setText("");
            rightArea.setText("");
            finalArea.setText("");

            resetPipeline();
            statusLabel.setText("●  Ready | Waiting for input");
            statusLabel.setForeground(MUTED);

            return;
        }

        if (e.getSource() == sortButton) {

            String input = inputField.getText();

            sortButton.setEnabled(false);
            clearButton.setEnabled(false);

            originalArea.setText("");
            leftArea.setText("");
            rightArea.setText("");
            finalArea.setText("");

            resetPipeline();

            statusLabel.setText("●  Processing...");
            statusLabel.setForeground(BLUE);

            updateStage(inputStatus, "01  INPUT", "Running...");

            Thread worker = new Thread(() -> {

                try {

                    DataPrep prep = new DataPrep();
                    int[][] parts = prep.prepare(input);

                    int[] original = new int[
                        parts[0].length + parts[1].length
                    ];

                    int index = 0;

                    for (int value : parts[0]) {
                        original[index++] = value;
                    }

                    for (int value : parts[1]) {
                        original[index++] = value;
                    }

                    SwingUtilities.invokeLater(() -> {
                        originalArea.setText(Arrays.toString(original));
                        updateStage(inputStatus, "01  INPUT", "Completed");
                        updateStage(divideStatus, "02  DIVIDE", "Completed");
                        updateStage(sortStatus, "03  SORT", "Running...");
                    });

                    SortThread sort1 = new SortThread(parts[0]);
                    SortThread sort2 = new SortThread(parts[1]);

                    sort1.start();
                    sort2.start();

                    sort1.join();
                    sort2.join();

                    int[] left = sort1.getSortedArray();
                    int[] right = sort2.getSortedArray();

                    SwingUtilities.invokeLater(() -> {
                        leftArea.setText(Arrays.toString(left));
                        rightArea.setText(Arrays.toString(right));
                        updateStage(sortStatus, "03  SORT", "Completed");
                        updateStage(mergeStatus, "04  MERGE", "Running...");
                    });

                    MergeThread merge = new MergeThread(left, right);

                    merge.start();
                    merge.join();

                    int[] finalArray = merge.getMergedArray();

                    SwingUtilities.invokeLater(() -> {

                        finalArea.setText(Arrays.toString(finalArray));

                        updateStage(mergeStatus, "04  MERGE", "Completed");

                        statusLabel.setText("●  Completed successfully");
                        statusLabel.setForeground(GREEN);
                    });

                } catch (IllegalArgumentException ex) {

                    SwingUtilities.invokeLater(() -> {

                        JOptionPane.showMessageDialog(
                            SortingGUI.this,
                            ex.getMessage(),
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE
                        );

                        statusLabel.setText("●  Invalid input");
                        statusLabel.setForeground(Color.RED);
                        resetPipeline();
                    });

                } catch (InterruptedException ex) {

                    Thread.currentThread().interrupt();

                    SwingUtilities.invokeLater(() -> {

                        statusLabel.setText("●  Operation interrupted");
                        statusLabel.setForeground(Color.RED);
                    });

                } finally {

                    SwingUtilities.invokeLater(() -> {
                        sortButton.setEnabled(true);
                        clearButton.setEnabled(true);
                    });
                }
            });

            worker.start();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new SortingGUI());
    }
}
