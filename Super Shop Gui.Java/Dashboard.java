import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Super Shop Billing Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel(
                "SUPER SHOP BILLING MANAGEMENT SYSTEM",
                JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(30, 90, 70));

        JPanel panel = new JPanel(new GridLayout(5, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        String[] features = {
                "Add Product",
                "View Product",
                "Search Product",
                "Update Product",
                "Delete Product",
                "Shopping Cart",
                "Billing",
                "Inventory",
                "Login",
                "Exit"
        };

        for (String feature : features) {

            JButton btn = new JButton(feature);
            btn.setFont(new Font("Arial", Font.BOLD, 16));

            panel.add(btn);

            btn.addActionListener(e -> {

                if (feature.equals("Exit")) {
                    System.exit(0);
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            feature + " Selected!");
                }
            });
        }

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}