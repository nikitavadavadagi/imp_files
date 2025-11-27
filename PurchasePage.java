import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.text.MessageFormat;
import java.util.LinkedHashMap;
import java.util.Map;

public class PurchasePage extends JFrame {

    private JTable productTable;
    private DefaultTableModel productTableModel;
    private DefaultTableModel billTableModel;
    private JTable billTable;
    private JLabel totalLabel;
    private JComboBox<String> categoryComboBox;

    private final Map<String, Object[][]> categoryData = new LinkedHashMap<>();
    private final String[] productColumns = {"Select", "Product", "Unit Price (₹)", "Quantity"};

    public PurchasePage() {
        setTitle("Bakery Product Billing");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(255, 235, 205));

        initializeData();

        // 🔵 Main Title at the Top
        JLabel mainTitleLabel = new JLabel("🧾 Purchase Products from Sweet Crumbs", SwingConstants.CENTER);
        mainTitleLabel.setFont(new Font("Lucida Calligraphy", Font.BOLD, 26));
        mainTitleLabel.setOpaque(true);
        mainTitleLabel.setBackground(new Color(255, 218, 185));
        mainTitleLabel.setForeground(new Color(90, 40, 10));
        mainTitleLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(mainTitleLabel, BorderLayout.NORTH);

        // 🔴 Section Title in Red Font
        JLabel purchaseSectionTitle = new JLabel("🛍️ Purchase", SwingConstants.CENTER);
        purchaseSectionTitle.setFont(new Font("Lucida Calligraphy", Font.BOLD, 30));
        purchaseSectionTitle.setForeground(Color.RED);
        purchaseSectionTitle.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        // Category Dropdown
        categoryComboBox = new JComboBox<>(categoryData.keySet().toArray(new String[0]));
        categoryComboBox.setFont(new Font("SansSerif", Font.PLAIN, 16));
        categoryComboBox.addActionListener(e -> updateProductTable());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(255, 235, 205));
        topPanel.add(new JLabel("Select Category:"));
        topPanel.add(categoryComboBox);

        // Product Table Setup
        productTableModel = new DefaultTableModel(null, productColumns) {
            public boolean isCellEditable(int row, int column) {
                return column == 0 || column == 3; // Select and Quantity editable
            }

            public Class<?> getColumnClass(int column) {
                return switch (column) {
                    case 0 -> Boolean.class;
                    case 2, 3 -> Integer.class;
                    default -> String.class;
                };
            }
        };

        productTable = new JTable(productTableModel);
        productTable.setRowHeight(26);
        styleTable(productTable);
        JScrollPane productScrollPane = new JScrollPane(productTable);
        productScrollPane.setBorder(BorderFactory.createTitledBorder("Select Products and Quantity"));

        // ➕ Add to Bill Button
        JButton addButton = new JButton("➕ Add to Bill");
        addButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        addButton.setBackground(new Color(255, 200, 100));
        addButton.addActionListener(e -> addToBill());

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(255, 235, 205));
        centerPanel.add(purchaseSectionTitle, BorderLayout.NORTH);
        centerPanel.add(productScrollPane, BorderLayout.CENTER);
        centerPanel.add(addButton, BorderLayout.SOUTH);

        JPanel fullCenter = new JPanel(new BorderLayout());
        fullCenter.setBackground(new Color(255, 235, 205));
        fullCenter.add(topPanel, BorderLayout.NORTH);
        fullCenter.add(centerPanel, BorderLayout.CENTER);

        add(fullCenter, BorderLayout.CENTER);

        // Bill Table Setup
        billTableModel = new DefaultTableModel(new Object[]{"Product", "Unit Price", "Quantity", "Total"}, 0);
        billTable = new JTable(billTableModel);
        styleTable(billTable);
        JScrollPane billScrollPane = new JScrollPane(billTable);
        billScrollPane.setBorder(BorderFactory.createTitledBorder("Bill Summary"));

        // Total and Print Button
        totalLabel = new JLabel("Total: ₹0", SwingConstants.RIGHT);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton printButton = new JButton("🖨️ Print Bill");
        printButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        printButton.setBackground(new Color(255, 180, 80));
        printButton.addActionListener(e -> printBill());

        JPanel printPanel = new JPanel(new BorderLayout());
        printPanel.setBackground(new Color(255, 235, 205));
        printPanel.add(totalLabel, BorderLayout.CENTER);
        printPanel.add(printButton, BorderLayout.EAST);

        JPanel billPanel = new JPanel(new BorderLayout());
        billPanel.setBackground(new Color(255, 235, 205));
        billPanel.add(billScrollPane, BorderLayout.CENTER);
        billPanel.add(printPanel, BorderLayout.SOUTH);
        billPanel.setPreferredSize(new Dimension(400, getHeight()));
        add(billPanel, BorderLayout.EAST);

        // ⬅️ Back to Home Button at Bottom
        JButton backButton = new JButton("⬅️ Back to Home");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        backButton.setBackground(new Color(255, 180, 80));
        backButton.addActionListener(e -> {
            new HomePage().setVisible(true);
            this.dispose();
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBackground(new Color(255, 235, 205));
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load initial category
        updateProductTable();
    }

    private void initializeData() {
        categoryData.put("Batters", new Object[][]{
                {false, "Wafers", 30, 1},
                {false, "Waffles", 50, 1},
                {false, "Pound Cakes", 120, 1},
                {false, "Layer Cakes", 140, 1},
                {false, "Muffins", 60, 1}
        });

        categoryData.put("Bread", new Object[][]{
                {false, "Sandwichbreads", 80, 1},
                {false, "Batard", 70, 1},
                {false, "Floorbreads", 65, 1},
                {false, "Fruitbreads", 90, 1},
                {false, "Sweet breads", 100, 1}
        });

        categoryData.put("Cookies", new Object[][]{
                {false, "Shortbread", 45, 1},
                {false, "Langues de Chat", 55, 1},
                {false, "Chocolate Chip", 70, 1},
                {false, "Butter cake", 60, 1},
                {false, "Fruit cookies", 65, 1}
        });

        categoryData.put("Biscuits", new Object[][]{
                {false, "Maria/ Tea", 30, 1},
                {false, "Sandwich", 40, 1},
                {false, "Digestive", 35, 1},
                {false, "Speculaas/ Gingerbread", 50, 1}
        });
    }

    private void updateProductTable() {
        productTableModel.setRowCount(0);
        String selectedCategory = (String) categoryComboBox.getSelectedItem();
        Object[][] products = categoryData.get(selectedCategory);
        for (Object[] row : products) {
            productTableModel.addRow(new Object[]{row[0], row[1], row[2], row[3]});
        }
    }

    private void addToBill() {
        int grandTotal = 0;
        for (int i = 0; i < productTableModel.getRowCount(); i++) {
            boolean selected = (boolean) productTableModel.getValueAt(i, 0);
            if (selected) {
                String name = (String) productTableModel.getValueAt(i, 1);
                int price = (int) productTableModel.getValueAt(i, 2);
                int qty;
                try {
                    qty = (int) productTableModel.getValueAt(i, 3);
                    if (qty <= 0) throw new NumberFormatException();  // Handle invalid quantity
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Invalid quantity for " + name);
                    return;
                }

                // Add selected item to the bill table
                int total = price * qty;
                billTableModel.addRow(new Object[]{name, price, qty, total});
                grandTotal += total;
            }
        }

        totalLabel.setText("Total: ₹" + grandTotal);  // Update total label
    }

    private void printBill() {
        try {
            boolean complete = billTable.print(JTable.PrintMode.FIT_WIDTH,
                    new MessageFormat("Bakery Bill Summary"),
                    new MessageFormat("Page {0}"));
            if (!complete) {
                JOptionPane.showMessageDialog(this, "Printing was cancelled.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Printing failed: " + ex.getMessage());
        }
    }

    private void styleTable(JTable table) {
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setGridColor(Color.LIGHT_GRAY);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(255, 222, 173)); // Navajo white
        header.setFont(new Font("SansSerif", Font.BOLD, 15));
        header.setForeground(new Color(60, 30, 10));

        // Alternate row colors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            final Color evenRowColor = new Color(255, 250, 230);
            final Color oddRowColor = Color.WHITE;

            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, val, isSelected, hasFocus, row, col);
                c.setBackground(row % 2 == 0 ? evenRowColor : oddRowColor);
                return c;
            }
        });

        // Center-align unit price and quantity columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Unit Price
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Quantity
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PurchasePage().setVisible(true));
    }
}

