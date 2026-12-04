import javax.swing.*;
import java.awt.*;

public class Billing extends JFrame {

    JTextField customerField, productField, quantityField, priceField;
    JTextArea billArea;

    public Billing() {

        setTitle("Super Shop Billing System");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("SUPER SHOP BILLING");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(150, 20, 350, 35);
        panel.add(title);

        JLabel customerLabel = new JLabel("Customer Name:");
        customerLabel.setBounds(40, 90, 130, 25);
        panel.add(customerLabel);

        customerField = new JTextField();
        customerField.setBounds(180, 90, 300, 25);
        panel.add(customerField);

        JLabel productLabel = new JLabel("Product Name:");
        productLabel.setBounds(40, 140, 130, 25);
        panel.add(productLabel);

        productField = new JTextField();
        productField.setBounds(180, 140, 300, 25);
        panel.add(productField);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(40, 190, 130, 25);
        panel.add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(180, 190, 300, 25);
        panel.add(quantityField);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(40, 240, 130, 25);
        panel.add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(180, 240, 300, 25);
        panel.add(priceField);

        JButton generateButton = new JButton("Generate Bill");
        generateButton.setBounds(100, 290, 150, 35);
        panel.add(generateButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(280, 290, 100, 35);
        panel.add(clearButton);

        billArea = new JTextArea();
        billArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(billArea);
        scrollPane.setBounds(40, 350, 500, 170);
        panel.add(scrollPane);

        generateButton.addActionListener(e -> generateBill());

        clearButton.addActionListener(e -> {
            customerField.setText("");
            productField.setText("");
            quantityField.setText("");
            priceField.setText("");
            billArea.setText("");
        });

        add(panel);
        setVisible(true);
    }

    private void generateBill() {
        try {
            String customer = customerField.getText();
            String product = productField.getText();

            int quantity = Integer.parseInt(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());

            if (customer.isEmpty() || product.isEmpty()
                    || quantity <= 0 || price < 0) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid information!");
                return;
            }

            double total = quantity * price;

            billArea.setText(
                    "========== SUPER SHOP ==========\n" +
                    "Customer: " + customer + "\n" +
                    "Product: " + product + "\n" +
                    "Quantity: " + quantity + "\n" +
                    "Price: Tk " + price + "\n" +
                    "--------------------------------\n" +
                    "TOTAL BILL: Tk " + total + "\n" +
                    "================================"
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid quantity and price!");
        }
    }

    public static void main(String[] args) {
        new Billing();
    }
}

