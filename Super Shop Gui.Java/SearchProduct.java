import javax.swing.*;
import java.awt.*;

public class SearchProduct extends JFrame {

    public SearchProduct() {

        setTitle("Search Product - Super Shop");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 15));
        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("SEARCH PRODUCT");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField searchField = new JTextField();

        JLabel result = new JLabel("Search Result: ");

        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");
        JButton backButton = new JButton("Back");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Product ID / Name:"));
        panel.add(searchField);

        panel.add(searchButton);
        panel.add(clearButton);

        panel.add(backButton);
        panel.add(result);

        searchButton.addActionListener(e -> {

            String search = searchField.getText().trim();

            if (search.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please enter Product ID or Name!");
            } else {
                result.setText("Search: " + search);

                JOptionPane.showMessageDialog(
                        this,
                        "Search interface is working.\n"
                                + "Connect product data to find actual results.");
            }
        });

        clearButton.addActionListener(e -> {
            searchField.setText("");
            result.setText("Search Result: ");
        });

        backButton.addActionListener(e -> dispose());

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchProduct());
    }
}