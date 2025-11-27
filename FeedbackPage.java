import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FeedbackPage extends JFrame {

    private JTextField nameField, emailField;
    private JComboBox<String> ratingBox;
    private JTextArea commentArea;

    public FeedbackPage() {
        setTitle("📝 Customer Feedback - Sweet Crumbs Bakery");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel header = new JLabel("🧁 We Value Your Feedback!", JLabel.CENTER);
        header.setFont(new Font("Serif", Font.BOLD, 24));
        header.setOpaque(true);
        header.setBackground(new Color(255, 204, 153));
        header.setForeground(new Color(90, 30, 10));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(header, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(255, 248, 230));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        nameField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Email:"), gbc);
        emailField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        // Rating
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Rating (1-5):"), gbc);
        ratingBox = new JComboBox<>(new String[]{"1", "2", "3", "4", "5"});
        gbc.gridx = 1;
        formPanel.add(ratingBox, gbc);

        // Comment
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(new JLabel("Comments:"), gbc);
        commentArea = new JTextArea(5, 20);
        commentArea.setLineWrap(true);
        commentArea.setWrapStyleWord(true);
        JScrollPane commentScroll = new JScrollPane(commentArea);
        gbc.gridx = 1;
        formPanel.add(commentScroll, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 248, 230));
        JButton submitBtn = new JButton("Submit");
        JButton clearBtn = new JButton("Clear");
        JButton backButton = new JButton("Back to Home");

        submitBtn.setBackground(new Color(255, 204, 102));
        clearBtn.setBackground(new Color(240, 180, 180));
        backButton.setBackground(new Color(255, 180, 180));

        buttonPanel.add(submitBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(backButton); // Add the back button
        add(buttonPanel, BorderLayout.SOUTH);

        // Button Actions
        submitBtn.addActionListener(e -> handleSubmit());
        clearBtn.addActionListener(e -> clearForm());
        backButton.addActionListener(e -> goToHomePage());
    }

    private void handleSubmit() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String rating = (String) ratingBox.getSelectedItem();
        String comments = commentArea.getText().trim();

        if (name.isEmpty() || email.isEmpty() || comments.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please complete all fields.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // In real app, store this to DB or file
        JOptionPane.showMessageDialog(this,
                "🎉 Thank you for your feedback, " + name + "!\nRating: " + rating + " stars.",
                "Feedback Submitted", JOptionPane.INFORMATION_MESSAGE);

        clearForm();
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        ratingBox.setSelectedIndex(0);
        commentArea.setText("");
    }

    // Method to go back to the home page
    private void goToHomePage() {
        HomePage homePage = new HomePage(); // Assuming you have a HomePage JFrame class
        homePage.setVisible(true);
        this.dispose(); // Close the current FeedbackPage frame
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FeedbackPage().setVisible(true));
    }
}
