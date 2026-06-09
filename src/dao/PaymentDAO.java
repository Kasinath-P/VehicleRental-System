package dao;

import java.sql.*;
import java.util.*;
import model.Payment;
import util.DBConnection;

public class PaymentDAO {

    // ADD Payment
    public boolean addPayment(int booking_id, double amount, String payment_date, String payment_method) {
        String sql = "INSERT INTO payments (booking_id, amount, payment_date, payment_method) VALUES (?, ?, ?, ?)";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setInt(1, booking_id);
            stmt.setDouble(2, amount);
            stmt.setString(3, payment_date);
            stmt.setString(4, payment_method);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // GET ALL Payments
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Payment p = new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("booking_id"),
                    rs.getDouble("amount"),
                    rs.getString("payment_date"),
                    rs.getString("payment_method")
                );
                payments.add(p);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return payments;
    }

    // GET Payment by ID
    public Payment getPaymentById(int payment_id) {
        String sql = "SELECT * FROM payments WHERE payment_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, payment_id);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Payment p = new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("booking_id"),
                    rs.getDouble("amount"),
                    rs.getString("payment_date"),
                    rs.getString("payment_method")
                );
                rs.close();
                stmt.close();
                return p;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    // GET Payments by Booking
    public List<Payment> getPaymentsByBooking(int booking_id) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE booking_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, booking_id);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Payment p = new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("booking_id"),
                    rs.getDouble("amount"),
                    rs.getString("payment_date"),
                    rs.getString("payment_method")
                );
                payments.add(p);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return payments;
    }

    // GET Total Revenue
    public double getTotalRevenue() {
        String sql = "SELECT SUM(amount) as total FROM payments";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                double total = rs.getDouble("total");
                rs.close();
                stmt.close();
                return total;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return 0;
    }

    // GET Total Payment Count
    public int getTotalPayments() {
        String sql = "SELECT COUNT(*) as count FROM payments";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                int count = rs.getInt("count");
                rs.close();
                stmt.close();
                return count;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return 0;
    }
}