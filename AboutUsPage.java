import javax.swing.*;
import java.awt.*;

public class AboutUsPage extends JFrame {

    public AboutUsPage() {
        setTitle("Sweet Crumbs Bakery - Home");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Welcome label without icons (just the text centered)
        JLabel welcomeLabel = new JLabel("💖 Welcome to Sweet Crumbs Bakery 💖", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Georgia", Font.BOLD, 30));
        welcomeLabel.setForeground(new Color(102, 51, 0)); // Color for text
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(welcomeLabel, BorderLayout.NORTH);

        // Main content panel with vertical layout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(255, 250, 240)); // Light pastel

        // Load and resize image to 1200x150
        ImageIcon originalIcon = new ImageIcon("images/home-page.jpg");
        if (originalIcon.getIconWidth() == -1) {
            JOptionPane.showMessageDialog(this, "Image not found. Check 'images/home-page.jpg' path!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Image scaledImage = originalIcon.getImage().getScaledInstance(1200, 150, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        mainPanel.add(imageLabel);

        // About Us Box with colorful paragraphs and green or blue text color
        JTextArea aboutUsArea = new JTextArea(
                "Sweet Crumbs Bakery was founded in 2020 in a cozy little corner of the Bangalore city by Ms. Nikita B, a passionate baker known for her magical hands and heartwarming cakes. " +
                        "What started as a small family kitchen operation with just one oven and a dream has grown into one of the most beloved bakeries in town.\n\n" +
                        "Our philosophy is simple — bake with love, serve with joy. Every morning, our team arrives before sunrise to begin crafting breads, pastries, and sweets from scratch. " +
                        "We use locally sourced ingredients, follow traditional recipes, and blend them with modern twists that suit every generation's taste.\n\n" +
                        "Whether you're grabbing a coffee and croissant on the go, ordering a birthday cake for a loved one, or just craving a mid-week treat, " +
                        "Sweet Crumbs Bakery welcomes you with the comforting aroma of home. Our loyal customers say it's not just the food, it's the feeling that brings them back.\n\n" +
                        "Over the years, we’ve expanded our menu and even opened new branches, but the heart of our bakery remains the same: " +
                        "a commitment to quality, creativity, and the joy of sharing something sweet with the world."
        );

        styleTextArea(aboutUsArea, new Color(255, 240, 220), "Georgia", new Color(34, 139, 34)); // Green color for "About Us"
        JPanel aboutBox = createTitledBox("🏠 About Us", aboutUsArea, new Color(180, 120, 90));
        mainPanel.add(aboutBox);

        // Products Description Box with red font color
        JTextArea productsArea = new JTextArea(
                "🍰 Cake Slice - Rich, moist, and perfect for celebrations.\n" +
                        "🥖 Bread - Freshly baked daily, soft and delicious.\n" +
                        "🍪 Cookies - Loaded with chocolate chips and love.\n" +
                        "🍕 Pizza - Handmade crust, loaded with toppings.\n" +
                        "🍔 Burger - Juicy patty on a buttery bun.\n" +
                        "🍌 Banana Chips - Crispy, sweet and salty.\n" +
                        "🥐 Pastry - Flaky, cream-filled delight.\n" +
                        "🍩 Donut - Glazed and irresistible.\n" +
                        "🍮 Custard - Creamy and rich, a classic.\n" +
                        "🍫 Brownie - Fudgy and indulgent with every bite."
        );
        styleProductTextArea(productsArea, Color.RED, "SansSerif"); // Red color for product listings
        JPanel productBox = createTitledBox("🧁 Our Products", productsArea, new Color(70, 130, 180));
        mainPanel.add(productBox);

        // Add main panel to scroll pane
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        // Add Back Button at the bottom
        JButton backButton = new JButton("🔙 Back to Home");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(new Color(139, 69, 19));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.setPreferredSize(new Dimension(200, 40));
        backButton.setMaximumSize(new Dimension(200, 40));
        backButton.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose(); // Close the current AboutUsPage
        });

        // Wrapper panel for spacing
        JPanel backPanel = new JPanel();
        backPanel.setBackground(mainPanel.getBackground());
        backPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 30, 10));
        backPanel.add(backButton);

        // Add to main panel
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(backPanel);

        setVisible(true);
    }

    private void styleTextArea(JTextArea area, Color bg, String fontName, Color textColor) {
        area.setFont(new Font(fontName, Font.PLAIN, 16));
        area.setBackground(bg);
        area.setForeground(textColor); // Set the font color
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    }

    private void styleProductTextArea(JTextArea area, Color fontColor, String fontName) {
        area.setFont(new Font(fontName, Font.BOLD, 16));
        area.setForeground(fontColor); // Red color for product text
        area.setBackground(Color.WHITE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
    }

    private JPanel createTitledBox(String title, JTextArea content, Color borderColor) {
        JPanel box = new JPanel(new BorderLayout());
        box.setBackground(content.getBackground());
        box.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(borderColor, 2),
                title,
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Serif", Font.BOLD, 20),
                borderColor
        ));
        box.add(content, BorderLayout.CENTER);
        box.setMaximumSize(new Dimension(1100, 250));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        return box;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AboutUsPage::new);
    }
}
