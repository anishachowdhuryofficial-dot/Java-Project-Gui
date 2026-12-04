import javax.swing.*;
import java.awt.*;

public class CustomerInfo extends JFrame {

    JTextField idField, nameField, phoneField, emailField;
    JTextArea addressField, displayArea;

    public CustomerInfo() {

        setTitle("Customer Information");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("CUSTOMER INFORMATION");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setBounds(130, 20, 350, 35);
        panel.add(title);

        JLabel idLabel = new JLabel("Customer ID:");
        idLabel.setBounds(40, 90, 120, 25);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(180, 90, 300, 30);
        panel.add(idField);

        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(40, 140, 130, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 140, 300, 30);
        panel.add(nameField);

        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setBounds(40, 190, 130, 25);
        panel.add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(180, 190, 300, 30);
        panel.add(phoneField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 240, 120, 25);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(180, 240, 300, 30);
        panel.add(emailField);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(40, 290, 120, 25);
        panel.add(addressLabel);

        addressField = new JTextArea();
        addressField.setLineWrap(true);

        JScrollPane addressScroll = new JScrollPane(addressField);
        addressScroll.setBounds(180, 290, 300, 55);
        panel.add(addressScroll);

        JButton saveButton = new JButton("Save");
        saveButton.setBounds(100, 365, 120, 35);
        panel.add(saveButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(260, 365, 120, 35);
        panel.add(clearButton);
JButton backButton = new JButton("Back to Main Menu");
backButton.setBounds(190, 600, 200, 35);
panel.add(backButton);

      displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(40, 420, 500, 160);
        panel.add(scrollPane);

        saveButton.addActionListener(e -> saveCustomer());

        clearButton.addActionListener(e -> {
            idField.setText("");
            nameField.setText("");
            phoneField.setText("");
            emailField.setText("");
            addressField.setText("");
        });

        add(panel);
        setVisible(true);
    }

    private void saveCustomer() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (id.isEmpty() || name.isEmpty()
                || phone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill ID, Name and Phone!");

            return;
        }

        displayArea.setText(
                "CUSTOMER DETAILS\n" +
                        "-----------------------------\n" +
                        "Customer ID: " + id + "\n" +
                        "Name: " + name + "\n" +
                        "Phone: " + phone + "\n" +
                        "Email: " + email + "\n" +
                        "Address: " + address);

        JOptionPane.showMessageDialog(this,
                "Customer Information Saved!");
    }

    public static void main(String[] args) {
        new CustomerInfo();
    }
}