import javax.swing.*;
import java.awt.*;

public class ProductsPage extends JFrame {

    public ProductsPage() {
        setTitle("Product Page");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0)); // No gaps

        // Title
        JLabel titleLabel = new JLabel("Our Products", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Serif", Font.ITALIC | Font.BOLD, 30));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Grid panel
        JPanel imagePanel = new JPanel(new GridLayout(4, 3, 10, 10)); // 4 rows x 3 columns
        imagePanel.setBackground(new Color(255, 248, 220));
        imagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Product Data
        String[][] productData = {
                {"images/cake.jpg", "₹250"},
                {"images/bread-image.jpg", "₹80"},
                {"images/banana-chips.jpg", "₹50"},
                {"images/burger.jpg", "₹120"},
                {"images/Pizza.jpg", "₹300"},
                {"images/buiscuit.jpg", "₹60"},
                {"images/cake1.jpg", "₹270"},
                {"images/cookies.jpg", "₹90"},
                {"images/pastry.jpg", "₹150"},
                {"images/Donuts.jpg", "₹60"},
                {"images/muffins.jpg", "₹75"},
                {"images/pies.jpg", "₹90"}
        };

        for (String[] product : productData) {
            String path = product[0];
            String price = product[1];

            JPanel layeredPanel = new JPanel();
            layeredPanel.setLayout(new OverlayLayout(layeredPanel));
            layeredPanel.setBackground(new Color(255, 248, 220));
            layeredPanel.setPreferredSize(new Dimension(280, 180));

            JLabel priceLabel = new JLabel(price);
            priceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            priceLabel.setForeground(Color.WHITE);
            priceLabel.setOpaque(true);
            priceLabel.setBackground(new Color(0, 0, 0, 150));
            priceLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            priceLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);
            priceLabel.setAlignmentY(Component.BOTTOM_ALIGNMENT);

            JLabel imageLabel;
            ImageIcon icon = new ImageIcon(path);
            if (icon.getIconWidth() == -1) {
                imageLabel = new JLabel("Image not found", SwingConstants.CENTER);
            } else {
                Image img = icon.getImage().getScaledInstance(280, 180, Image.SCALE_SMOOTH);
                imageLabel = new JLabel(new ImageIcon(img));
            }
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            imageLabel.setAlignmentY(Component.CENTER_ALIGNMENT);

            layeredPanel.add(priceLabel);
            layeredPanel.add(imageLabel);
            imagePanel.add(layeredPanel);
        }

        add(imagePanel, BorderLayout.CENTER);

        // Back Button Panel aligned right
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(imagePanel.getBackground());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JButton backButton = new JButton("🔙 Back to Home");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(new Color(139, 69, 19));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(200, 40));

        backButton.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });

        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductsPage().setVisible(true));
    }
}
