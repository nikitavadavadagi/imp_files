import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame {
    public HomePage() {
        setTitle("🎨 Welcome to Home Page");
        setSize(1200, 800);  // Same size as NewPage
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header Panel with Gradient and Image
        JPanel headerPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(255, 204, 153);
                Color color2 = new Color(255, 153, 102);
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(1200, 180));

        // Load and scale bakery image to 1200x150
        ImageIcon originalIcon = new ImageIcon("images/home-page.jpg");
        if (originalIcon.getIconWidth() == -1) {
            JOptionPane.showMessageDialog(this, "Image not found. Please check the path!", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            Image scaledImage = originalIcon.getImage().getScaledInstance(1200, 150, Image.SCALE_SMOOTH);  // Resize image to 1200x150
            ImageIcon resizedIcon = new ImageIcon(scaledImage);
            JLabel imageLabel = new JLabel(resizedIcon);
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            headerPanel.add(imageLabel, BorderLayout.CENTER);
        }

        // Stylish Title Label with a Rainbow Gradient
        JLabel titleLabel = new JLabel("🎉 Welcome to Sweet Crumbs Bakery", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Lucida Calligraphy", Font.BOLD, 32)); // Stylish, elegant font
        titleLabel.setForeground(new Color(90, 30, 10)); // Keep the same rich brown color

        // Adding gradient color effect to the title
        titleLabel.setText("<html><font color='#FF5733'>🎉 Welcome </font><font color='#FFCD00'>to </font><font color='#00FF7F'>Sweet </font><font color='#1E90FF'>Crumbs </font><font color='#8A2BE2'>Bakery</font></html>");

        headerPanel.add(titleLabel, BorderLayout.SOUTH);

        // Center Panel with Buttons
        JPanel centerPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        centerPanel.setBackground(new Color(255, 245, 235));

        // Buttons
        JButton btnAboutUs = createStyledButton("📘 About Us", new Color(255, 204, 204));
        JButton btnProducts = createStyledButton("🍞 Products", new Color(204, 255, 204));
        JButton btnOrders = createStyledButton("📦 Orders", new Color(204, 229, 255));
        JButton btnPurchase = createStyledButton("🛒 Purchase", new Color(255, 255, 204));
        JButton btnFeedback = createStyledButton("📝 Feedback", new Color(229, 204, 255));
        JButton btnExit = createStyledButton("🚪 Exit", new Color(255, 204, 153));

        centerPanel.add(btnAboutUs);
        centerPanel.add(btnProducts);
        centerPanel.add(btnOrders);
        centerPanel.add(btnPurchase);
        centerPanel.add(btnFeedback);
        centerPanel.add(btnExit);

        // Button Actions
        btnProducts.addActionListener(e -> new ProductsPage().setVisible(true));
        btnOrders.addActionListener(e -> new OrdersPage().setVisible(true));
        btnPurchase.addActionListener(e -> new PurchasePage().setVisible(true));
        btnAboutUs.addActionListener(e -> new AboutUsPage().setVisible(true));
        btnFeedback.addActionListener(e -> new FeedbackPage().setVisible(true));
        btnExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Add Panels to Frame
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(new Color(60, 30, 10));
        button.setBorder(BorderFactory.createLineBorder(new Color(120, 60, 20), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomePage().setVisible(true));
    }
}
