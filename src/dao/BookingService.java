package dao;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingService {

    // CALCULATE DAYS between two dates
    public int calculateDays(String start_date, String end_date) {
        try {
            LocalDate start = LocalDate.parse(start_date);
            LocalDate end = LocalDate.parse(end_date);
            long days = ChronoUnit.DAYS.between(start, end);
            return (int) days;
        } catch (Exception e) {
            System.out.println("❌ Error: Invalid date format! Use YYYY-MM-DD");
            return 0;
        }
    }

    // CALCULATE RENTAL CHARGE (days × daily_rate)
    public double calculateRentalCharge(int days, double daily_rate) {
        return days * daily_rate;
    }

    // CALCULATE TOTAL AMOUNT (rental_charge + damage_fee)
    public double calculateTotalAmount(double rental_charge, double damage_fee) {
        return rental_charge + damage_fee;
    }

    // VALIDATE DATES
    public boolean validateDates(String start_date, String end_date) {
        try {
            LocalDate start = LocalDate.parse(start_date);
            LocalDate end = LocalDate.parse(end_date);
            LocalDate today = LocalDate.now();

            // Check if start date is in the past
            if (start.isBefore(today)) {
                System.out.println("❌ Start date cannot be in the past!");
                return false;
            }

            // Check if end date is after start date
            if (end.isBefore(start) || end.isEqual(start)) {
                System.out.println("❌ End date must be after start date!");
                return false;
            }

            return true;
        } catch (Exception e) {
            System.out.println("❌ Invalid date format! Use YYYY-MM-DD (example: 2025-06-15)");
            return false;
        }
    }

    // CHECK if dates format is correct
    public boolean isValidDateFormat(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}