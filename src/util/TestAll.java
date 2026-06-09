package util;

import java.util.List;
import dao.*;
import model.*;

public class TestAll {
    public static void main(String[] args) {
        
        System.out.println("========== TESTING ALL CLASSES ==========\n");

        // Create DAOs
        VehicleDAO vehicleDAO = new VehicleDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        BookingDAO bookingDAO = new BookingDAO();
        PaymentDAO paymentDAO = new PaymentDAO();
        BookingService service = new BookingService();

        // ============ TEST 1: Add Vehicle ============
        System.out.println("TEST 1: Adding Vehicle...");
        boolean addVeh = vehicleDAO.addVehicle("Maruti", "Alto", "Car", 1500);
        System.out.println(addVeh ? "✓ Vehicle added\n" : "✗ Failed\n");

        // ============ TEST 2: View All Vehicles ============
        System.out.println("TEST 2: Viewing All Vehicles...");
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        System.out.println("Total vehicles: " + vehicles.size());
        for (Vehicle v : vehicles) {
            v.display();
        }
        System.out.println();

        // ============ TEST 3: Add Customer ============
        System.out.println("TEST 3: Adding Customer...");
        boolean addCust = customerDAO.addCustomer("Test User", "9999999999", "test@email.com");
        System.out.println(addCust ? "✓ Customer added\n" : "✗ Failed\n");

        // ============ TEST 4: View All Customers ============
        System.out.println("TEST 4: Viewing All Customers...");
        List<Customer> customers = customerDAO.getAllCustomers();
        System.out.println("Total customers: " + customers.size());
        for (Customer c : customers) {
            c.display();
        }
        System.out.println();

        // ============ TEST 5: Calculate Days and Rental Charge ============
        System.out.println("TEST 5: Calculate Rental...");
        String start = "2026-06-20";
        String end = "2026-06-23";
        
        if (service.validateDates(start, end)) {
            int days = service.calculateDays(start, end);
            double charge = service.calculateRentalCharge(days, 1500); // Vehicle 1 rate
            System.out.println("Start: " + start);
            System.out.println("End: " + end);
            System.out.println("Days: " + days);
            System.out.println("Daily Rate: ₹1500");
            System.out.println("Rental Charge: ₹" + charge);
            System.out.println();
        }

        // ============ TEST 6: Create Booking ============
        System.out.println("TEST 6: Creating Booking...");
        int customerId = 1;  
        int vehicleId = 1;   
        int days = service.calculateDays("2026-06-20", "2026-06-23");
        double rentalCharge = service.calculateRentalCharge(days, 1500);
        
        boolean booking = bookingDAO.createBooking(customerId, vehicleId, "2026-06-20", "2026-06-23", days, rentalCharge);
        System.out.println(booking ? "✓ Booking created\n" : "✗ Failed\n");

        // ============ TEST 7: View All Bookings ============
        System.out.println("TEST 7: Viewing All Bookings...");
        List<Booking> bookings = bookingDAO.getAllBookings();
        System.out.println("Total bookings: " + bookings.size());
        for (Booking b : bookings) {
            b.display();
        }
        System.out.println();

        // ============ TEST 8: Add Payment ============
        System.out.println("TEST 8: Adding Payment...");
        if (bookings.size() > 0) {
            int bookingId = bookings.get(bookings.size() - 1).booking_id;
            double amount = bookings.get(bookings.size() - 1).total_amount;
            
            boolean payment = paymentDAO.addPayment(bookingId, amount, "2026-06-23", "CASH");
            System.out.println(payment ? "✓ Payment added\n" : "✗ Failed\n");
        }

        // ============ TEST 9: View All Payments ============
        System.out.println("TEST 9: Viewing All Payments...");
        List<Payment> payments = paymentDAO.getAllPayments();
        System.out.println("Total payments: " + payments.size());
        for (Payment p : payments) {
            p.display();
        }
        System.out.println();

        // ============ TEST 10: Total Revenue ============
        System.out.println("TEST 10: Total Revenue...");
        double totalRevenue = paymentDAO.getTotalRevenue();
        int totalPayments = paymentDAO.getTotalPayments();
        System.out.println("Total Payments: " + totalPayments);
        System.out.println("Total Revenue: ₹" + totalRevenue);
        System.out.println();

        System.out.println("========== ALL TESTS COMPLETE ==========");
    }
}