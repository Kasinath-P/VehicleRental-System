package model;

public class Vehicle {
    public int vehicle_id;
    public String brand;
    public String model;
    public String vehicle_type;
    public double rate_per_day;
    public boolean is_available;

    // Constructor
    public Vehicle(int vehicle_id, String brand, String model, String vehicle_type, 
                   double rate_per_day, boolean is_available) {
        this.vehicle_id = vehicle_id;
        this.brand = brand;
        this.model = model;
        this.vehicle_type = vehicle_type;
        this.rate_per_day = rate_per_day;
        this.is_available = is_available;
    }

    // Display vehicle info
    public void display() {
        System.out.println("ID: " + vehicle_id + " | Brand: " + brand + " | Model: " + model + 
                         " | Type: " + vehicle_type + " | Rate: ₹" + rate_per_day + 
                         " | Available: " + (is_available ? "Yes" : "No"));
    }
}