package unikl.edu.my.code;

import java.sql.*;

/**
 *
 * @author haziq 
 * 
 * - AHMAD HAZIQ BIN NOR HASSAN
 * - ADAM HAIQAL BIN JAFFAR
 */
public class Items {
    // Create object for DB connection
    private final DatabaseConnection dbConnection = new DatabaseConnection("inventorytracker.db");
    private final Connection connection = dbConnection.getConnection();
    
    // Constructor // not using it but I just put it here.
    public Items() {
    }
    
    // Method to insert data into items table inside the DB
    public void insertItems(String product_name, String sku_id, int item_qty,double unit_price, String supplier, String location) throws SQLException {
        
        double total_value = unit_price * item_qty;
        String query = "INSERT INTO items (product_name, sku_number, item_qty, unit_price, total_value, supplier, location) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, product_name);
        statement.setString(2, sku_id);
        statement.setInt(3, item_qty);
        statement.setDouble(4, unit_price);
        statement.setDouble(5, total_value);
        statement.setString(6, supplier);
        statement.setString(7, location);
        statement.execute();
        //dbConnection.closeConnection();
    }
    
    // Update the items in the DB
    public void updateItems(String product_name, String sku_id, int item_qty,double unit_price, String supplier, String location, int id) throws SQLException {
        
        double total_value = unit_price * item_qty;
        String query = "UPDATE items SET product_name = ?, sku_number = ?, item_qty = ?, unit_price = ?, total_value = ?, supplier = ?, location = ? WHERE id = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, product_name);
        statement.setString(2, sku_id);
        statement.setInt(3, item_qty);
        statement.setDouble(4, unit_price);
        statement.setDouble(5, total_value);
        statement.setString(6, supplier);
        statement.setString(7, location);
        statement.setInt(8, id);
        statement.executeUpdate();
        //dbConnection.closeConnection();
    }
    
    // Delete selected row in DB
    public void deleteItems(int id) throws SQLException {
        
        String query = "DELETE FROM items WHERE id = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, id);
        statement.executeUpdate();
        //dbConnection.closeConnection();
    }
    
    // This method is to SELECT all the rows inside the table items.
    public ResultSet getItems() throws SQLException {
        String query = "SELECT * FROM items ORDER by id ASC";
        PreparedStatement statement = connection.prepareStatement(query);
        ResultSet resultSet = statement.executeQuery();
        return resultSet;
    }
    
    public void checkEmptyInput(String... inputs) throws EmptyInputException {
        for (String input : inputs) {
            if (input.isEmpty()) {
                throw new EmptyInputException("Input cannot be empty.");
            }
        }
    }
    
    public void checkNegativeNumber(double... inputs) throws NegativeNumberException {
        for (double input : inputs) {
            if (input < 0) {
                throw new NegativeNumberException("Input cannot be a negative number.");
            }
        }
    }
}
