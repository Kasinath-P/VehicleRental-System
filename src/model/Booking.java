package model;

public class Booking {
    public int booking_id;
    public int customer_id;
    public int vehicle_id;
    public String start_date;
    public String end_date;
    public int total_days;
    public double rental_charge;
    public double damage_fee;
    public double total_amount;
    public String booking_status;

    // Constructor
    public Booking(int booking_id, int customer_id, int vehicle_id, String start_date, 
                   String end_date, int total_days, double rental_charge, double damage_fee, 
                   double total_amount, String booking_status) {
        this.booking_id = booking_id;
        this.customer_id = customer_id;
        this.vehicle_id = vehicle_id;
        this.start_date = start_date;
        this.end_date = end_date;
        this.total_days = total_days;
        this.rental_charge = rental_charge;
        this.damage_fee = damage_fee;
        this.total_amount = total_amount;
        this.booking_status = booking_status;
    }

    // Display booking info
    public void display() {
        System.out.println("BookingID: " + booking_id + " | Customer: " + customer_id + 
                         " | Vehicle: " + vehicle_id + " | From: " + start_date + 
                         " To: " + end_date + " | Days: " + total_days + 
                         " | Rental: ₹" + rental_charge + " | Damage: ₹" + damage_fee + 
                         " | Total: ₹" + total_amount + " | Status: " + booking_status);
    }
}