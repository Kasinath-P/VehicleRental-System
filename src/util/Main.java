package util;

import java.util.Scanner;
import java.util.List;
import dao.*;
import model.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static VehicleDAO vehicleDAO = new VehicleDAO();
    static CustomerDAO customerDAO = new CustomerDAO();
    static BookingDAO bookingDAO = new BookingDAO();
    static PaymentDAO paymentDAO = new PaymentDAO();
    static BookingService service = new BookingService();

    public static void main(String[] args) {
        System.out.println("✓ Welcome to Vehicle Rental System!");
        DBConnection.getConnection();
        
        mainMenu();
    }

    // ============ MAIN MENU ============
    public static void mainMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("        VEHICLE RENTAL SYSTEM");
            System.out.println("=".repeat(50));
            System.out.println("1. Vehicle Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Booking Management");
            System.out.println("4. Payment Management");
            System.out.println("5. Exit");
            System.out.println("=".repeat(50));
            System.out.print("Enter choice (1-5): ");
            
            int choice = getIntInput();
            switch (choice) {
                case 1:
                    vehicleMenu();
                    break;
                case 2:
                    customerMenu();
                    break;
                case 3:
                    bookingMenu();
                    break;
                case 4:
                    paymentMenu();
                    break;
                case 5:
                    System.out.println("\n✓ Thank you! Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // ============ VEHICLE MENU ============
    public static void vehicleMenu() {
        while (true) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("        VEHICLE MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add Vehicle");
            System.out.println("2. View All Vehicles");
            System.out.println("3. Delete Vehicle");
            System.out.println("4. Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Enter choice (1-4): ");
            
            int choice = getIntInput();
            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    viewAllVehicles();
                    break;
                case 3:
                    deleteVehicle();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // Add Vehicle
    public static void addVehicle() {
        System.out.println("\n--- Add New Vehicle ---");
        System.out.print("Brand: ");
        String brand = sc.nextLine();
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Vehicle Type (Car/Bike/Van): ");
        String type = sc.nextLine();
        System.out.print("Rate per Day (₹): ");
        double rate = getDoubleInput();

        if (vehicleDAO.addVehicle(brand, model, type, rate)) {
            System.out.println("✓ Vehicle added successfully!");
        } else {
            System.out.println("❌ Failed to add vehicle!");
        }
    }

    // View All Vehicles
    public static void viewAllVehicles() {
        System.out.println("\n--- All Vehicles ---");
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }
        for (Vehicle v : vehicles) {
            v.display();
        }
    }

    // Delete Vehicle
    public static void deleteVehicle() {
        System.out.println("\n--- Delete Vehicle ---");
        System.out.print("Enter Vehicle ID: ");
        int id = getIntInput();
        System.out.print("Confirm delete? (yes/no): ");
        String confirm = sc.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (vehicleDAO.deleteVehicle(id)) {
                System.out.println("✓ Vehicle deleted!");
            } else {
                System.out.println("❌ Failed to delete!");
            }
        }
    }

    // ============ CUSTOMER MENU ============
    public static void customerMenu() {
        while (true) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("        CUSTOMER MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Delete Customer");
            System.out.println("4. Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Enter choice (1-4): ");
            
            int choice = getIntInput();
            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    viewAllCustomers();
                    break;
                case 3:
                    deleteCustomer();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // Add Customer
    public static void addCustomer() {
        System.out.println("\n--- Add New Customer ---");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        if (customerDAO.addCustomer(name, phone, email)) {
            System.out.println("✓ Customer added successfully!");
        } else {
            System.out.println("❌ Failed to add customer!");
        }
    }

    // View All Customers
    public static void viewAllCustomers() {
        System.out.println("\n--- All Customers ---");
        List<Customer> customers = customerDAO.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer c : customers) {
            c.display();
        }
    }

    // Delete Customer
    public static void deleteCustomer() {
        System.out.println("\n--- Delete Customer ---");
        System.out.print("Enter Customer ID: ");
        int id = getIntInput();
        System.out.print("Confirm delete? (yes/no): ");
        String confirm = sc.nextLine();
        
        if (confirm.equalsIgnoreCase("yes")) {
            if (customerDAO.deleteCustomer(id)) {
                System.out.println("✓ Customer deleted!");
            } else {
                System.out.println("❌ Failed to delete!");
            }
        }
    }

    // ============ BOOKING MENU ============
    public static void bookingMenu() {
        while (true) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("        BOOKING MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Create Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. View Bookings by Customer");
            System.out.println("4. Return Vehicle (Complete Booking)");
            System.out.println("5. Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Enter choice (1-5): ");
            
            int choice = getIntInput();
            switch (choice) {
                case 1:
                    createBooking();
                    break;
                case 2:
                    viewAllBookings();
                    break;
                case 3:
                    viewBookingsByCustomer();
                    break;
                case 4:
                    returnVehicle();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // Create Booking
    public static void createBooking() {
        System.out.println("\n--- Create New Booking ---");
        
        System.out.print("Customer ID: ");
        int customerId = getIntInput();
        if (customerDAO.getCustomerById(customerId) == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        System.out.print("Vehicle ID: ");
        int vehicleId = getIntInput();
        if (!vehicleDAO.isVehicleAvailable(vehicleId)) {
            System.out.println("❌ Vehicle not available!");
            return;
        }

        System.out.print("Start Date (YYYY-MM-DD): ");
        String startDate = sc.nextLine();
        System.out.print("End Date (YYYY-MM-DD): ");
        String endDate = sc.nextLine();

        // Validate dates
        if (!service.validateDates(startDate, endDate)) {
            return;
        }

        // Calculate days and rental charge
        int days = service.calculateDays(startDate, endDate);
        double dailyRate = vehicleDAO.getVehicleRate(vehicleId);
        double rentalCharge = service.calculateRentalCharge(days, dailyRate);

        System.out.println("\n--- Booking Summary ---");
        System.out.println("Days: " + days);
        System.out.println("Daily Rate: ₹" + dailyRate);
        System.out.println("Rental Charge: ₹" + rentalCharge);
        System.out.println("Damage Fee: ₹0 (Added on return)");
        System.out.println("Total Amount: ₹" + rentalCharge);

        // Create booking
        if (bookingDAO.createBooking(customerId, vehicleId, startDate, endDate, days, rentalCharge)) {
            // Mark vehicle as unavailable
            vehicleDAO.updateAvailability(vehicleId, false);
            System.out.println("\n✓ Booking created successfully!");
        } else {
            System.out.println("❌ Failed to create booking!");
        }
    }

    // View All Bookings
    public static void viewAllBookings() {
        System.out.println("\n--- All Bookings ---");
        List<Booking> bookings = bookingDAO.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking b : bookings) {
            b.display();
        }
    }

    // View Bookings by Customer
    public static void viewBookingsByCustomer() {
        System.out.println("\n--- View Bookings by Customer ---");
        System.out.print("Enter Customer ID: ");
        int customerId = getIntInput();
        
        List<Booking> bookings = bookingDAO.getBookingsByCustomer(customerId);
        if (bookings.isEmpty()) {
            System.out.println("No bookings found for this customer.");
            return;
        }
        for (Booking b : bookings) {
            b.display();
        }
    }

    // Return Vehicle
    public static void returnVehicle() {
        System.out.println("\n--- Return Vehicle ---");
        System.out.print("Enter Booking ID: ");
        int bookingId = getIntInput();
        
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("❌ Booking not found!");
            return;
        }

        if (!booking.booking_status.equals("ACTIVE")) {
            System.out.println("❌ Booking is already completed!");
            return;
        }

        System.out.print("Damage Fee (₹): ");
        double damageFee = getDoubleInput();

        if (bookingDAO.completeBooking(bookingId, damageFee)) {
            // Mark vehicle as available
            vehicleDAO.updateAvailability(booking.vehicle_id, true);
            
            double totalAmount = booking.rental_charge + damageFee;
            System.out.println("\n✓ Vehicle returned successfully!");
            System.out.println("Rental Charge: ₹" + booking.rental_charge);
            System.out.println("Damage Fee: ₹" + damageFee);
            System.out.println("Total Amount: ₹" + totalAmount);
        } else {
            System.out.println("❌ Failed to return vehicle!");
        }
    }

    // ============ PAYMENT MENU ============
    public static void paymentMenu() {
        while (true) {
            System.out.println("\n" + "-".repeat(50));
            System.out.println("        PAYMENT MANAGEMENT");
            System.out.println("-".repeat(50));
            System.out.println("1. Record Payment");
            System.out.println("2. View All Payments");
            System.out.println("3. View Payments by Booking");
            System.out.println("4. Total Revenue");
            System.out.println("5. Back to Main Menu");
            System.out.println("-".repeat(50));
            System.out.print("Enter choice (1-5): ");
            
            int choice = getIntInput();
            switch (choice) {
                case 1:
                    recordPayment();
                    break;
                case 2:
                    viewAllPayments();
                    break;
                case 3:
                    viewPaymentsByBooking();
                    break;
                case 4:
                    totalRevenue();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // Record Payment
    public static void recordPayment() {
        System.out.println("\n--- Record Payment ---");
        System.out.print("Booking ID: ");
        int bookingId = getIntInput();
        
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("❌ Booking not found!");
            return;
        }

        System.out.println("Total Amount Due: ₹" + booking.total_amount);
        System.out.print("Enter Payment Amount (₹): ");
        double amount = getDoubleInput();
        
        System.out.print("Payment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        
        System.out.print("Payment Method (CASH/CARD): ");
        String method = sc.nextLine();

        if (paymentDAO.addPayment(bookingId, amount, date, method)) {
            System.out.println("✓ Payment recorded successfully!");
        } else {
            System.out.println("❌ Failed to record payment!");
        }
    }

    // View All Payments
    public static void viewAllPayments() {
        System.out.println("\n--- All Payments ---");
        List<Payment> payments = paymentDAO.getAllPayments();
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }
        for (Payment p : payments) {
            p.display();
        }
    }

    // View Payments by Booking
    public static void viewPaymentsByBooking() {
        System.out.println("\n--- Payments by Booking ---");
        System.out.print("Enter Booking ID: ");
        int bookingId = getIntInput();
        
        List<Payment> payments = paymentDAO.getPaymentsByBooking(bookingId);
        if (payments.isEmpty()) {
            System.out.println("No payments found for this booking.");
            return;
        }
        for (Payment p : payments) {
            p.display();
        }
    }

    // Total Revenue
    public static void totalRevenue() {
        System.out.println("\n--- Revenue Report ---");
        double revenue = paymentDAO.getTotalRevenue();
        int count = paymentDAO.getTotalPayments();
        System.out.println("Total Payments: " + count);
        System.out.println("Total Revenue: ₹" + revenue);
    }

    // ============ UTILITY METHODS ============
    public static int getIntInput() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input!");
            return 0;
        }
    }

    public static double getDoubleInput() {
        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input!");
            return 0;
        }
    }
}