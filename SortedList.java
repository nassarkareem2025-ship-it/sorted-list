import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class SortedList extends JFrame{
    ArrayList<String> list = new ArrayList<>();
    private JTextField inputField = new JTextField(20);
    private JTextArea displayArea = new JTextArea(15, 30);
    private JButton addButton = new JButton("Add");
    private JButton searchButton = new JButton("Search");

    public SortedList() {
        setTitle("Sorted List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Enter a string:"));
        topPanel.add(inputField);
        topPanel.add(addButton);
        topPanel.add(searchButton);

        displayArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            String input = inputField.getText().trim();
            if (!input.isEmpty()) {
                add(input);
                displayArea.setText("List:\n" + toString());
                inputField.setText("");
            }
        });

        searchButton.addActionListener(e -> {
            String input = inputField.getText().trim();
            if (!input.isEmpty()) {
                String result = search(input);
                if (result != null) {
                    displayArea.append("\nFound: " + result);
                } else {
                    displayArea.append("\nNot found: " + input + " would be at position " + getInsertionIndex(input));
                }
                inputField.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
    new SortedList();
}
    public int getInsertionIndex(String target) {
        return binarySearch(target);
    }
    private int binarySearch(String target) {
        int low = 0;
        int high = list.size() - 1;
        int mid;

        while (low <= high) {
            mid = (low + high) / 2;
            if (target.compareTo(list.get(mid)) < 0) {
                high = mid - 1;
            } else if (target.compareTo(list.get(mid)) > 0) {
                low = mid + 1;
            } else {
                return mid;
            }
        }
        return low;
    }
    private void add(String target) {
        int index = binarySearch(target);
        list.add(index, target);
    }
    private String search(String target) {
        int index = binarySearch(target);
        if (index < list.size() && list.get(index).equals(target)) {
            return list.get(index);
        }
        return null;
    }
    public String toString() {
        String result = "";
        for (String s : list) {
            result += s + "\n";
        }
        return result;
    }
}
