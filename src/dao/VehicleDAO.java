package dao;

import java.sql.*;
import java.util.*;
import model.Vehicle;
import util.DBConnection;

public class VehicleDAO {

    // ADD Vehicle
    public boolean addVehicle(String brand, String model, String vehicle_type, double rate_per_day) {
        String sql = "INSERT INTO vehicles (brand, model, vehicle_type, rate_per_day, is_available) VALUES (?, ?, ?, ?, true)";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, brand);
            stmt.setString(2, model);
            stmt.setString(3, vehicle_type);
            stmt.setDouble(4, rate_per_day);
            
            int result = stmt.executeUpdate();
            stmt.close();
            
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
            return false;
        }
    }

    // GET ALL Vehicles
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        String sql = "SELECT * FROM vehicles";
        
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Vehicle v = new Vehicle(
                    rs.getInt("vehicle_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getString("vehicle_type"),
                    rs.getDouble("rate_per_day"),
                    rs.getBoolean("is_available")
                );
                vehicles.add(v);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving vehicles: " + e.getMessage());
        }
        return vehicles;
    }

    // GET Vehicle by ID
    public Vehicle getVehicleById(int vehicle_id) {
        String sql = "SELECT * FROM vehicles WHERE vehicle_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, vehicle_id);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Vehicle v = new Vehicle(
                    rs.getInt("vehicle_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getString("vehicle_type"),
                    rs.getDouble("rate_per_day"),
                    rs.getBoolean("is_available")
                );
                rs.close();
                stmt.close();
                return v;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving vehicle: " + e.getMessage());
        }
        return null;
    }

    // DELETE Vehicle
    public boolean deleteVehicle(int vehicle_id) {
        String sql = "DELETE FROM vehicles WHERE vehicle_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, vehicle_id);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting vehicle: " + e.getMessage());
            return false;
        }
    }

    // CHECK if vehicle is AVAILABLE
    public boolean isVehicleAvailable(int vehicle_id) {
        String sql = "SELECT is_available FROM vehicles WHERE vehicle_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, vehicle_id);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                boolean available = rs.getBoolean("is_available");
                rs.close();
                stmt.close();
                return available;
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error checking availability: " + e.getMessage());
        }
        return false;
    }

    // UPDATE Vehicle Availability
    public boolean updateAvailability(int vehicle_id, boolean available) {
        String sql = "UPDATE vehicles SET is_available = ? WHERE vehicle_id = ?";
        
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setBoolean(1, available);
            stmt.setInt(2, vehicle_id);
            
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error updating availability: " + e.getMessage());
            return false;
        }
    }

    // GET Vehicle Rate
    public double getVehicleRate(int vehicle_id) {
        Vehicle v = getVehicleById(vehicle_id);
        if (v != null) {
            return v.rate_per_day;
        }
        return 0;
    }
}