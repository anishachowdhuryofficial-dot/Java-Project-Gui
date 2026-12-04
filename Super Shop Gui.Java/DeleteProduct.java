import javax.swing.*;
import java.awt.*;

public class DeleteProduct extends JFrame {

    public DeleteProduct() {

        setTitle("Delete Product - Super Shop");
        setSize(450, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 20));
        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("DELETE PRODUCT");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JTextField idField = new JTextField();

        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Product ID:"));
        panel.add(idField);

        panel.add(deleteButton);
        panel.add(clearButton);

        deleteButton.addActionListener(e -> {

            String id = idField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter Product ID!");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete Product ID: " + id + "?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this,
                        "Delete request received.\n"
                                + "Connect InventoryManager to remove the product.");
                idField.setText("");
            }
        });

        clearButton.addActionListener(e -> idField.setText(""));

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DeleteProduct());
    }
}