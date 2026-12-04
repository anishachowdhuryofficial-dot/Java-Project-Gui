import javax.swing.*;
import java.awt.*;

public class AddProduct extends JFrame {

    public AddProduct() {
        setTitle("Add Product");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField price = new JTextField();
        JTextField quantity = new JTextField();

        panel.add(new JLabel("Product ID:"));
        panel.add(id);

        panel.add(new JLabel("Product Name:"));
        panel.add(name);

        panel.add(new JLabel("Price:"));
        panel.add(price);

        panel.add(new JLabel("Quantity:"));
        panel.add(quantity);

        JButton addButton = new JButton("Add Product");
        panel.add(addButton);

        addButton.addActionListener(e -> {
            try {
                String productId = id.getText().trim();
                String productName = name.getText().trim();
                double productPrice = Double.parseDouble(price.getText());
                int productQuantity = Integer.parseInt(quantity.getText());

                if (productId.isEmpty() || productName.isEmpty()
                        || productPrice <= 0 || productQuantity < 0) {
                    throw new IllegalArgumentException();
                }

                JOptionPane.showMessageDialog(this,
                        "Product Added Successfully!");

                id.setText("");
                name.setText("");
                price.setText("");
                quantity.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid product information!");
            }
        });

        add(panel);
        setVisible(true);
    }
}