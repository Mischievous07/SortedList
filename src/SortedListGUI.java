import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SortedListGUI extends JFrame {

    private SortedList sortedList;
    private JTextField inputField;
    private JTextField searchField;
    private JTextArea outputArea;

    public SortedListGUI() {
        super("Sorted List Manager");

        sortedList = new SortedList();
        inputField = new JTextField(15);
        searchField = new JTextField(15);
        outputArea = new JTextArea(15, 40);
        outputArea.setEditable(false);

        JButton addButton = new JButton("Add String");
        JButton searchButton = new JButton("Search");

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Enter String:"));
        inputPanel.add(inputField);
        inputPanel.add(addButton);

        JPanel searchPanel = new JPanel();
        searchPanel.add(new JLabel("Search String:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.CENTER);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        // Add button action
        addButton.addActionListener(e -> {
            String text = inputField.getText().trim();
            if (!text.isEmpty()) {
                sortedList.add(text);
                outputArea.append("Added: " + text + "\n");
                outputArea.append("List: " + sortedList + "\n\n");
                inputField.setText("");
            }
        });

        // Search button action
        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().trim();
            if (!searchTerm.isEmpty()) {
                int result = sortedList.search(searchTerm);

                if (result >= 0) {
                    outputArea.append("Search: \"" + searchTerm + "\" FOUND at index " + result + "\n\n");
                } else {
                    int insertionPoint = -(result + 1);
                    outputArea.append("Search: \"" + searchTerm + "\" NOT FOUND.\n");
                    outputArea.append("It would be inserted at index: " + insertionPoint + "\n\n");
                }
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        new SortedListGUI();
    }
}
