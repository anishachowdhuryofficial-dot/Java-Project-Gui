import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Login() {

        setTitle("Super Shop - Admin Login");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));

        JLabel title = new JLabel("SUPER SHOP LOGIN");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(90, 35, 300, 35);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 110, 100, 25);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160, 110, 220, 30);
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 165, 100, 25);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 165, 220, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 230, 110, 35);
        panel.add(loginButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(230, 230, 110, 35);
        panel.add(clearButton);

        loginButton.addActionListener(e -> checkLogin());

        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
        });

        add(panel);
        setVisible(true);
    }

    private void checkLogin() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.equals("admin") && password.equals("1234")) {

            JOptionPane.showMessageDialog(this,
                    "Login Successful!");

            new Dashboard();
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}