import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BillManager {
  public static void saveBill(String customerName, double totalAmount) throws SQLException {
      Connection connection = DatabaseConnection.getConnection();
      String query = "INSERT INTO bill (customer_name, total_amount) VALUES (?, ?)";
      PreparedStatement statement = connection.prepareStatement(query);
      statement.setString(1, customerName);
      statement.setDouble(2, totalAmount);
      statement.executeUpdate();
  }
}

