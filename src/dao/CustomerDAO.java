package dao;

import java.sql.*;
import java.util.*;
import model.Customer;
import util.DBConnection;

public class CustomerDAO {

    // ADD Customer
    public boolean addCustomer(String customer_name, String phone_number, String email_address) {
        String sql = "INSERT INTO customers (customer_name, phone_number, email_address) VALUES (?, ?, ?)";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, customer_name);
            stmt.setString(2, phone_number);
            stmt.setString(3, email_address);
            
            int result = stmt.executeUpdate();
            stmt.close();
            
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error adding customer: " + e.getMessage());
            return false;
        }
    }

    // GET ALL Customers
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("email_address")
                );
                customers.add(c);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving customers: " + e.getMessage());
        }
        return customers;
    }

    // GET Customer by ID
    public Customer getCustomerById(int customer_id) {
        String sql = "SELECT * FROM customers WHERE customer_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, customer_id);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("email_address")
                );
                rs.close();
                stmt.close();
                return c;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving customer: " + e.getMessage());
        }
        return null;
    }

    // UPDATE Customer
    public boolean updateCustomer(int customer_id, String phone_number, String email_address) {
        String sql = "UPDATE customers SET phone_number = ?, email_address = ? WHERE customer_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, phone_number);
            stmt.setString(2, email_address);
            stmt.setInt(3, customer_id);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error updating customer: " + e.getMessage());
            return false;
        }
    }

    // DELETE Customer
    public boolean deleteCustomer(int customer_id) {
        String sql = "DELETE FROM customers WHERE customer_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, customer_id);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting customer: " + e.getMessage());
            return false;
        }
    }
}