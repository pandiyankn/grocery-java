import java.sql.*;

public class InventoryManager {
    public static ResultSet getInventoryItem(String itemName) throws SQLException {
        Connection connection = DatabaseConnection.getConnection();
        String query = "SELECT * FROM inventory WHERE name = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, itemName);
        return statement.executeQuery();
    }
}

