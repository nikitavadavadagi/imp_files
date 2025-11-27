import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Loginpage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox showPasswordCheckBox;
    private JButton loginButton, closeButton;

    public Loginpage() {
        setTitle("Login - Bakery Management System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Background panel with image
        JPanel backgroundPanel = new JPanel() {
            ImageIcon background = new ImageIcon(getClass().getResource("/login_bg.jpg")); // Ensure this image is in resources

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(null);
        // 🖼️ Top panel for title and image
        JPanel topPanel = new JPanel();
        topPanel.setLayout(null);
        topPanel.setBounds(0, 0, 1200, 200); // Reserve vertical space for both title and image
        topPanel.setOpaque(false); // So it doesn't override background

// 🟨 Title Label (Above Image)
        JLabel mainTitle = new JLabel("Bakery Shop Management System", JLabel.CENTER);
        mainTitle.setFont(new Font("Verdana", Font.BOLD, 28));
        mainTitle.setForeground(Color.RED);
        mainTitle.setBounds(0, 0, 1200, 50);
        topPanel.add(mainTitle);

// 🖼️ Banner Image
        ImageIcon bannerIcon = new ImageIcon("images/home-page.jpg");
        Image bannerImage = bannerIcon.getImage().getScaledInstance(1200, 150, Image.SCALE_SMOOTH);
        JLabel bannerLabel = new JLabel(new ImageIcon(bannerImage));
        bannerLabel.setBounds(0, 50, 1200, 150);
        topPanel.add(bannerLabel);

        backgroundPanel.add(topPanel);


        // 🔴 Main Title
        JLabel titleLabel = new JLabel("Bakery Shop Management", JLabel.CENTER);
        titleLabel.setFont(new Font("Verdana", Font.BOLD, 36));
        titleLabel.setForeground(Color.RED);
        titleLabel.setBounds(300, 50, 600, 50);
        backgroundPanel.add(titleLabel);

        // 🟦 Login Subheading
        JLabel loginLabel = new JLabel("LOGIN", JLabel.CENTER);
        loginLabel.setFont(new Font("Arial", Font.BOLD, 28));
        loginLabel.setForeground(Color.BLACK);
        loginLabel.setBounds(500, 230, 200, 30);
        backgroundPanel.add(loginLabel);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(400, 300, 150, 30);
        userLabel.setForeground(Color.BLACK);
        userLabel.setFont(new Font("Arial", Font.BOLD, 20));
        backgroundPanel.add(userLabel);

        // Username Field
        usernameField = new JTextField();
        usernameField.setBounds(550, 300, 250, 30);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameField.setBackground(Color.WHITE);
        usernameField.setForeground(Color.BLACK);
        usernameField.setBorder(new LineBorder(Color.GRAY, 1));
        backgroundPanel.add(usernameField);

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(400, 360, 150, 30);
        passLabel.setForeground(Color.BLACK);
        passLabel.setFont(new Font("Arial", Font.BOLD, 20));
        backgroundPanel.add(passLabel);

        // Password Field
        passwordField = new JPasswordField();
        passwordField.setBounds(550, 360, 250, 30);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBackground(Color.WHITE);
        passwordField.setForeground(Color.BLACK);
        passwordField.setBorder(new LineBorder(Color.GRAY, 1));
        backgroundPanel.add(passwordField);

        // Show Password Checkbox
        showPasswordCheckBox = new JCheckBox("Show Password");
        showPasswordCheckBox.setBounds(550, 410, 200, 25);
        showPasswordCheckBox.setFont(new Font("Arial", Font.PLAIN, 16));
        showPasswordCheckBox.setForeground(Color.BLACK);
        showPasswordCheckBox.setOpaque(false);
        showPasswordCheckBox.addActionListener(e -> {
            passwordField.setEchoChar(showPasswordCheckBox.isSelected() ? (char) 0 : '•');
        });
        backgroundPanel.add(showPasswordCheckBox);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(480, 480, 100, 40);
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.addActionListener(e -> handleLogin());
        backgroundPanel.add(loginButton);

        // Close Button
        closeButton = new JButton("Close");
        closeButton.setBounds(620, 480, 100, 40);
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.addActionListener(e -> System.exit(0));
        backgroundPanel.add(closeButton);

        setContentPane(backgroundPanel);
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.equals("admin") && password.equals("nikita123")) {
            JOptionPane.showMessageDialog(this, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            new HomePage().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Loginpage().setVisible(true));
    }
}