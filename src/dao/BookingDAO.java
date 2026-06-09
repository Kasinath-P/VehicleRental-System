package dao;

import java.sql.*;
import java.util.*;
import model.Booking;
import util.DBConnection;

public class BookingDAO {

    // CREATE Booking
    public boolean createBooking(int customer_id, int vehicle_id, String start_date, 
                                 String end_date, int total_days, double rental_charge) {
        double total_amount = rental_charge; // Initially no damage fee
        
        String sql = "INSERT INTO bookings (customer_id, vehicle_id, start_date, end_date, " +
                     "total_days, rental_charge, damage_fee, total_amount, booking_status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, 0, ?, 'ACTIVE')";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setInt(1, customer_id);
            stmt.setInt(2, vehicle_id);
            stmt.setString(3, start_date);
            stmt.setString(4, end_date);
            stmt.setInt(5, total_days);
            stmt.setDouble(6, rental_charge);
            stmt.setDouble(7, total_amount);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // GET ALL Bookings
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Booking b = new Booking(
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getString("start_date"),
                    rs.getString("end_date"),
                    rs.getInt("total_days"),
                    rs.getDouble("rental_charge"),
                    rs.getDouble("damage_fee"),
                    rs.getDouble("total_amount"),
                    rs.getString("booking_status")
                );
                bookings.add(b);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return bookings;
    }

    // GET Booking by ID
    public Booking getBookingById(int booking_id) {
        String sql = "SELECT * FROM bookings WHERE booking_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, booking_id);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Booking b = new Booking(
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getString("start_date"),
                    rs.getString("end_date"),
                    rs.getInt("total_days"),
                    rs.getDouble("rental_charge"),
                    rs.getDouble("damage_fee"),
                    rs.getDouble("total_amount"),
                    rs.getString("booking_status")
                );
                rs.close();
                stmt.close();
                return b;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    // GET Bookings by Customer
    public List<Booking> getBookingsByCustomer(int customer_id) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE customer_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, customer_id);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Booking b = new Booking(
                    rs.getInt("booking_id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getString("start_date"),
                    rs.getString("end_date"),
                    rs.getInt("total_days"),
                    rs.getDouble("rental_charge"),
                    rs.getDouble("damage_fee"),
                    rs.getDouble("total_amount"),
                    rs.getString("booking_status")
                );
                bookings.add(b);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return bookings;
    }

    // COMPLETE Booking (add damage fee)
    public boolean completeBooking(int booking_id, double damage_fee) {
        // First get the current rental charge
        Booking b = getBookingById(booking_id);
        if (b == null) return false;
        
        // Calculate new total amount
        double new_total = b.rental_charge + damage_fee;
        
        String sql = "UPDATE bookings SET booking_status = 'COMPLETED', damage_fee = ?, total_amount = ? WHERE booking_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setDouble(1, damage_fee);
            stmt.setDouble(2, new_total);
            stmt.setInt(3, booking_id);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // ============ SIMPLE CALCULATION METHODS ============

    // Calculate days between dates (user inputs manually)
    public double calculateRentalCharge(int days, double daily_rate) {
        return days * daily_rate;
    }

    // Calculate total (rental + damage)
    public double calculateTotal(double rental_charge, double damage_fee) {
        return rental_charge + damage_fee;
    }
}