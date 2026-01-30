import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;

public class GroceryBillingSystem extends JFrame {
    private JTextField itemIdaddField,itemIdField, itemNameField,itemNameaddField, itemPriceField,itemPriceaddField, itemQuantityField,itemQuantityaddField, itemCategoryField,itemCategoryaddField;
    private JTextField deleteIdField, deleteCategoryField;
    private JTextField orderNameField, orderIdField, orderCategoryField, orderQuantityField;
    private JTable inventoryTable;
    private DefaultTableModel tableModel;

    public GroceryBillingSystem() {
        setTitle("Grocery Billing System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Create a tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Create panels for each tab
        tabbedPane.addTab("Add Product", createAddProductPanel());
        tabbedPane.addTab("Delete Product", createDeleteProductPanel());
        tabbedPane.addTab("Update Product", createUpdateProductPanel());
        tabbedPane.addTab("Place Order", createOrderPanel());
        tabbedPane.addTab("Inventory", createInventoryPanel());

        // Add tabbed pane to the main frame
        add(tabbedPane);
        
        // Load inventory on startup
        loadInventory();
    }

    public JPanel createAddProductPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Add Product"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Product ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Product ID:"), gbc);
        itemIdaddField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(itemIdaddField, gbc);

        // Product Name
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Product Name:"), gbc);
        itemNameaddField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(itemNameaddField, gbc);

        // Price
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Price:"), gbc);
        itemPriceaddField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(itemPriceaddField, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Quantity:"), gbc);
        itemQuantityaddField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(itemQuantityaddField, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Category:"), gbc);
        itemCategoryaddField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(itemCategoryaddField, gbc);

        // Add Button
        JButton addButton = new JButton("Add Item");
        addButton.addActionListener(e -> addItem());
        gbc.gridx = 1; gbc.gridy = 5;
        panel.add(addButton, gbc);

        return panel;
    }

    private JPanel createDeleteProductPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Delete Product"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Delete by ID
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        deleteIdField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(deleteIdField, gbc);

        // Delete by Category
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Category:"), gbc);
        deleteCategoryField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(deleteCategoryField, gbc);

        // Delete Button
        JButton deleteButton = new JButton("Delete Item");
        deleteButton.addActionListener(e -> deleteItem());
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(deleteButton, gbc);

        return panel;
    }

    private JPanel createUpdateProductPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Add Product"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Product ID
    
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Product ID:"), gbc);
        itemIdField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(itemIdField, gbc);

        // New Price
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("New Price:"), gbc);
        itemPriceField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(itemPriceField, gbc);

        // New Quantity
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("New Quantity:"), gbc);
        itemQuantityField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(itemQuantityField, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Category:"), gbc);
        itemCategoryField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(itemCategoryField, gbc);

        // Update Button
        JButton updateButton = new JButton("Update Item");
        updateButton.addActionListener(e -> updateItem());
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(updateButton, gbc);

        return panel;
    }

    private JPanel createOrderPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Place Order"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Customer Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Customer Name:"), gbc);
        orderNameField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(orderNameField, gbc);

        // Product ID
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Product ID:"), gbc);
        orderIdField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(orderIdField, gbc);

        // Category
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Category:"), gbc);
        orderCategoryField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(orderCategoryField, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Quantity:"), gbc);
        orderQuantityField = new JTextField(10);
        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(orderQuantityField, gbc);

        // Order Button
        JButton orderButton = new JButton("Place Order");
        orderButton.addActionListener(e -> placeOrder());
        gbc.gridx = 1; gbc.gridy = 4;
        panel.add(orderButton, gbc);

        return panel;
    }

    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Inventory"));

        // Inventory table
        String[] columnNames = {"ID", "Product Name", "Price", "Quantity", "Category"};
        tableModel = new DefaultTableModel(columnNames, 0);
        inventoryTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadInventory() {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "SELECT * FROM inventory";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            tableModel.setRowCount(0); // Clear existing rows
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                int quantity = resultSet.getInt("quantity");
                String category = resultSet.getString("category");
                tableModel.addRow(new Object[]{id, name, price, quantity, category});
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading inventory.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void addItem() {
        //itemIdField.setText("shan");
        String idText = this.itemIdaddField.getText();
        String name = itemNameaddField.getText();
        String priceText = itemPriceaddField.getText();
        String quantityText = itemQuantityaddField.getText();
        String category = itemCategoryaddField.getText();
        
        System.out.println(idText);

        // Validation
        if (idText.isEmpty() || name.isEmpty() || priceText.isEmpty() || quantityText.isEmpty() || category.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id;
        double price;
        int quantity;
        try {
            id = Integer.parseInt(idText);
            price = Double.parseDouble(priceText);
            quantity = Integer.parseInt(quantityText);
            if (id < 0 || price < 0 || quantity < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid ID, price, and quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the product ID is unique in the given category
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "SELECT COUNT(*) FROM inventory WHERE id = ? AND category = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.setString(2, category);
            ResultSet resultSet = statement.executeQuery();
            resultSet.next();
            if (resultSet.getInt(1) > 0 && resultSet.getString(2)!="") {
                JOptionPane.showMessageDialog(this, "An item with this ID already exists in this category.", "Input Error", JOptionPane.ERROR_MESSAGE);
                connection.close();
                return;
            }

            // Insert into the database
            String insertQuery = "INSERT INTO inventory (id, name, price, quantity, category) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement insertStatement = connection.prepareStatement(insertQuery);
            insertStatement.setInt(1, id);
            insertStatement.setString(2, name);
            insertStatement.setDouble(3, price);
            insertStatement.setInt(4, quantity);
            insertStatement.setString(5, category);
            insertStatement.executeUpdate(); // Update the database
            connection.close();
            loadInventory(); // Refresh the table
            //clearInputFields(); // Clear input fields
            itemIdaddField.setText("");itemNameaddField.setText("");itemPriceaddField.setText("");itemQuantityaddField.setText("");itemCategoryaddField.setText("");
            JOptionPane.showMessageDialog(this, "Item added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error adding item.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateItem() {
        String idText = itemIdField.getText();
        String priceText = itemPriceField.getText();
        String quantityText = itemQuantityField.getText();
        String category = itemCategoryField.getText();

        // Validation
        if (idText.isEmpty() || priceText.isEmpty() || quantityText.isEmpty() || category.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID, Price, Quantity, and Category are required.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id;
        double price;
        int quantity;
        try {
            id = Integer.parseInt(idText);
            price = Double.parseDouble(priceText);
            quantity = Integer.parseInt(quantityText);
            if (id < 0 || price < 0 || quantity < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid ID, price, and quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Update database
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "UPDATE inventory SET price = ?, quantity = ? WHERE id = ? AND category = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setDouble(1, price);
            statement.setInt(2, quantity);
            statement.setInt(3, id);
            statement.setString(4, category);
            int rowsUpdated = statement.executeUpdate(); // Update the database
            connection.close();
            if (rowsUpdated > 0) {
                loadInventory(); // Refresh the table
                //clearInputFields(); // Clear input fields
                itemIdField.setText("");itemPriceField.setText("");itemQuantityField.setText("");itemCategoryField.setText("");

                JOptionPane.showMessageDialog(this, "Item updated successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Item not found for update.", "Update Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating item.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void deleteItem() {
        String deleteId = deleteIdField.getText();
        String deleteCategory = deleteCategoryField.getText();

        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = null;

            if (!deleteId.isEmpty()) {
                query = "DELETE FROM inventory WHERE id = ? AND category = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setInt(1, Integer.parseInt(deleteId));
                statement.setString(2, deleteCategory);
                int rowsDeleted = statement.executeUpdate(); // Update the database
                connection.close();
                if (rowsDeleted > 0) {
                    loadInventory(); // Refresh the table
                    clearDeleteFields(); // Clear delete fields
                    JOptionPane.showMessageDialog(this, "Item deleted successfully by ID!");
                } else {
                    JOptionPane.showMessageDialog(this, "Item not found for deletion.", "Delete Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (!deleteCategory.isEmpty()) {
                query = "DELETE FROM inventory WHERE category = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, deleteCategory);
                int rowsDeleted = statement.executeUpdate(); // Update the database
                connection.close();
                if (rowsDeleted > 0) {
                    loadInventory(); // Refresh the table
                    clearDeleteFields(); // Clear delete fields
                    JOptionPane.showMessageDialog(this, "Item(s) deleted successfully by Category!");
                } else {
                    JOptionPane.showMessageDialog(this, "No items found in the specified category.", "Delete Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please provide an ID or Category to delete.", "Delete Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting item.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void placeOrder() {
        String customerName = orderNameField.getText();
        String category = orderCategoryField.getText();
        int id;
        int quantity;
        try {
            id = Integer.parseInt(orderIdField.getText());
            quantity = Integer.parseInt(orderQuantityField.getText());
            if (quantity <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid Product ID and Quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if the item exists and has enough quantity
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "SELECT * FROM inventory WHERE id = ? AND category = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.setString(2, category);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int availableQuantity = resultSet.getInt("quantity");
                if (availableQuantity < quantity) {
                    JOptionPane.showMessageDialog(this, "Not enough quantity available!", "Order Error", JOptionPane.ERROR_MESSAGE);
                    connection.close();
                    return;
                }

                // Decrement the quantity in the database
                decrementItemQuantity(id, quantity);

                // Generate PDF bill
                generateBill(customerName, id, quantity, resultSet.getString("name"), resultSet.getDouble("price"));

                // Reset fields after order
                loadInventory();
                clearOrderFields();

                JOptionPane.showMessageDialog(this, "Order placed successfully!");
                connection.close();
            } else {
                JOptionPane.showMessageDialog(this, "Item not found in the specified category.", "Order Error", JOptionPane.ERROR_MESSAGE);
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error processing order.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void decrementItemQuantity(int id, int quantity) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "UPDATE inventory SET quantity = quantity - ? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, quantity);
            statement.setInt(2, id);
            statement.executeUpdate(); // Update the database

            // Remove the item if quantity is zero
            checkAndRemoveItem(id);
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating inventory quantity.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void checkAndRemoveItem(int id) {
        try {
            Connection connection = DatabaseConnection.getConnection();
            String query = "DELETE FROM inventory WHERE id = ? AND quantity <= 0";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate(); // Update the database
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error removing item with zero quantity.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateBill(String customerName, int productId, int quantity, String productName, double price) {
        double totalAmount = price * quantity;
        String bill = "Grocery Store Bill\n\n"
                + "Customer Name: " + customerName + "\n"
                + "Product ID: " + productId + "\n"
                + "Product Name: " + productName + "\n"
                + "Quantity: " + quantity + "\n"
                + "Total Amount: $" + totalAmount + "\n";

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream("bill.pdf"));
            document.open();
            document.add(new Paragraph("Grocery Store Bill", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20)));
            document.add(new Paragraph("\nCustomer Name: " + customerName));
            document.add(new Paragraph("Product ID: " + productId));
            document.add(new Paragraph("Product Name: " + productName));
            document.add(new Paragraph("Quantity: " + quantity));
            document.add(new Paragraph("Total Amount: $" + totalAmount));
            document.close();
            JOptionPane.showMessageDialog(this, "Bill generated successfully! Check the project directory.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating PDF bill.", "PDF Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearInputFields() {
        itemIdField.setText("");
        itemNameField.setText("");
        itemPriceField.setText("");
        itemQuantityField.setText("");
        itemCategoryField.setText("");
    }

    private void clearDeleteFields() {
        deleteIdField.setText("");
        deleteCategoryField.setText("");
    }

    private void clearOrderFields() {
        orderNameField.setText("");
        orderIdField.setText("");
        orderCategoryField.setText("");
        orderQuantityField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GroceryBillingSystem app = new GroceryBillingSystem();
            app.setVisible(true);
        });
    }
}

class DatabaseConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/grocery_store"; // Change to your database URL
        String user = "postgres"; // Change to your username
        String password = "1234"; // Change to your password
        return DriverManager.getConnection(url, user, password);
    }
}
