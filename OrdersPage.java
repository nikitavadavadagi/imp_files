import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class OrdersPage extends JFrame {

    private JTextField nameField, phoneField, productField, qtyField, amountField, dateField;
    private JComboBox<String> paymentModeBox;
    private JTextArea addressArea;
    private JButton submitButton, updateButton, deleteButton, backButton;
    private JTable table;
    private DefaultTableModel tableModel;
    private int selectedCustomerId = -1;

    public OrdersPage() {
        setTitle("Customer Order Form");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(255, 204, 153)); // Light orange

        // 🖼️ Top image banner
        ImageIcon bannerIcon = new ImageIcon("images/home-page.jpg");
        Image bannerImg = bannerIcon.getImage().getScaledInstance(1200, 150, Image.SCALE_SMOOTH);
        JLabel bannerLabel = new JLabel(new ImageIcon(bannerImg));
        bannerLabel.setBounds(0, 0, 1200, 150);
        add(bannerLabel);

        // 🏷️ Title
        JLabel heading = new JLabel("Customer Order Management", JLabel.CENTER);
        heading.setFont(new Font("Serif", Font.BOLD, 36));
        heading.setForeground(new Color(255, 69, 0));
        heading.setBounds(300, 160, 600, 40);
        add(heading);

        // 🧾 Form Labels + Fields
        int leftX = 150, rightX = 650, labelWidth = 120, fieldWidth = 200, rowH = 30, rowGap = 40, startY = 220;

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(leftX, startY, labelWidth, rowH);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(leftX + labelWidth + 10, startY, fieldWidth, rowH);
        add(nameField);

        JLabel phoneLabel = new JLabel("Phone No:");
        phoneLabel.setBounds(leftX, startY + rowGap, labelWidth, rowH);
        add(phoneLabel);
        phoneField = new JTextField();
        phoneField.setBounds(leftX + labelWidth + 10, startY + rowGap, fieldWidth, rowH);
        add(phoneField);

        JLabel dateLabel = new JLabel("Order Date:");
        dateLabel.setBounds(leftX, startY + 2 * rowGap, labelWidth, rowH);
        add(dateLabel);
        dateField = new JTextField("2025-05-22");
        dateField.setBounds(leftX + labelWidth + 10, startY + 2 * rowGap, fieldWidth, rowH);
        add(dateField);

        JLabel productLabel = new JLabel("Product:");
        productLabel.setBounds(rightX, startY, labelWidth, rowH);
        add(productLabel);
        productField = new JTextField();
        productField.setBounds(rightX + labelWidth + 10, startY, fieldWidth, rowH);
        add(productField);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(rightX, startY + rowGap, labelWidth, rowH);
        add(qtyLabel);
        qtyField = new JTextField();
        qtyField.setBounds(rightX + labelWidth + 10, startY + rowGap, fieldWidth, rowH);
        add(qtyField);

        JLabel amountLabel = new JLabel("Amount (Rs):");
        amountLabel.setBounds(rightX, startY + 2 * rowGap, labelWidth, rowH);
        add(amountLabel);
        amountField = new JTextField();
        amountField.setBounds(rightX + labelWidth + 10, startY + 2 * rowGap, fieldWidth, rowH);
        add(amountField);

        JLabel paymentLabel = new JLabel("Payment Mode:");
        paymentLabel.setBounds(leftX, startY + 3 * rowGap, labelWidth, rowH);
        add(paymentLabel);
        paymentModeBox = new JComboBox<>(new String[]{"Cash", "Card", "UPI", "Online"});
        paymentModeBox.setBounds(leftX + labelWidth + 10, startY + 3 * rowGap, fieldWidth, rowH);
        add(paymentModeBox);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(rightX, startY + 3 * rowGap, labelWidth, rowH);
        add(addressLabel);
        addressArea = new JTextArea();
        JScrollPane addressScroll = new JScrollPane(addressArea);
        addressScroll.setBounds(rightX + labelWidth + 10, startY + 3 * rowGap, fieldWidth, 60);
        add(addressScroll);

        // 📥 Buttons
        submitButton = new JButton("Submit");
        submitButton.setBounds(420, 430, 100, 30);
        submitButton.addActionListener(e -> submitOrder());
        add(submitButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(530, 430, 100, 30);
        updateButton.addActionListener(e -> updateOrder());
        add(updateButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(640, 430, 100, 30);
        deleteButton.addActionListener(e -> deleteOrder());
        add(deleteButton);

        backButton = new JButton("Back to HomePage");
        backButton.setBounds(1000, 700, 160, 30);
        backButton.setBackground(new Color(255, 165, 0));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });
        add(backButton);

        // 📊 Table
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new String[]{
                "ID", "Name", "Phone", "Date", "Product", "Qty", "Amount (Rs)", "Payment", "Address"
        });

        table = new JTable(tableModel) {
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component comp = super.prepareRenderer(renderer, row, col);
                if (!isRowSelected(row)) {
                    comp.setBackground(row % 2 == 0 ? new Color(255, 229, 204) : Color.WHITE); // alternate rows
                }
                comp.setFont(new Font("Arial", Font.PLAIN, 14));
                return comp;
            }
        };
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(50, 480, 1100, 200);
        add(scroll);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                selectedCustomerId = (int) tableModel.getValueAt(row, 0);
                nameField.setText((String) tableModel.getValueAt(row, 1));
                phoneField.setText((String) tableModel.getValueAt(row, 2));
                dateField.setText(tableModel.getValueAt(row, 3).toString());
                productField.setText((String) tableModel.getValueAt(row, 4));
                qtyField.setText(tableModel.getValueAt(row, 5).toString());
                amountField.setText(tableModel.getValueAt(row, 6).toString());
                paymentModeBox.setSelectedItem(tableModel.getValueAt(row, 7).toString());
                addressArea.setText((String) tableModel.getValueAt(row, 8));
            }
        });

        fetchOrders();
    }

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/bakery", "root", "HEMAbasu75$");
    }

    private void submitOrder() {
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO customer_orders (name, phone_no, order_date, product_name, quantity, amount_rs, payment_mode, address) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nameField.getText());
            stmt.setString(2, phoneField.getText());
            stmt.setDate(3, Date.valueOf(dateField.getText()));
            stmt.setString(4, productField.getText());
            stmt.setInt(5, Integer.parseInt(qtyField.getText()));
            stmt.setDouble(6, Double.parseDouble(amountField.getText()));
            stmt.setString(7, (String) paymentModeBox.getSelectedItem());
            stmt.setString(8, addressArea.getText());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Order Added!");
            clearFields();
            fetchOrders();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void updateOrder() {
        if (selectedCustomerId == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to update.");
            return;
        }
        try (Connection conn = getConnection()) {
            String sql = "UPDATE customer_orders SET name=?, phone_no=?, order_date=?, product_name=?, quantity=?, amount_rs=?, payment_mode=?, address=? WHERE customer_id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nameField.getText());
            stmt.setString(2, phoneField.getText());
            stmt.setDate(3, Date.valueOf(dateField.getText()));
            stmt.setString(4, productField.getText());
            stmt.setInt(5, Integer.parseInt(qtyField.getText()));
            stmt.setDouble(6, Double.parseDouble(amountField.getText()));
            stmt.setString(7, (String) paymentModeBox.getSelectedItem());
            stmt.setString(8, addressArea.getText());
            stmt.setInt(9, selectedCustomerId);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Order Updated!");
            clearFields();
            fetchOrders();
            selectedCustomerId = -1;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void deleteOrder() {
        if (selectedCustomerId == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this order?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = getConnection()) {
                String sql = "DELETE FROM customer_orders WHERE customer_id=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, selectedCustomerId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Order Deleted!");
                clearFields();
                fetchOrders();
                selectedCustomerId = -1;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    private void fetchOrders() {
        try (Connection conn = getConnection()) {
            tableModel.setRowCount(0);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customer_orders");
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("phone_no"),
                        rs.getDate("order_date"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("amount_rs"),
                        rs.getString("payment_mode"),
                        rs.getString("address")
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        dateField.setText("");
        productField.setText("");
        qtyField.setText("");
        amountField.setText("");
        addressArea.setText("");
        selectedCustomerId = -1;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrdersPage().setVisible(true));
    }
}
