package model;

public class Payment {
    public int payment_id;
    public int booking_id;
    public double amount;
    public String payment_date;
    public String payment_method;

    // Constructor
    public Payment(int payment_id, int booking_id, double amount, String payment_date, String payment_method) {
        this.payment_id = payment_id;
        this.booking_id = booking_id;
        this.amount = amount;
        this.payment_date = payment_date;
        this.payment_method = payment_method;
    }

    // Display payment info
    public void display() {
        System.out.println("PaymentID: " + payment_id + " | Booking: " + booking_id + 
                         " | Amount: ₹" + amount + " | Date: " + payment_date + 
                         " | Method: " + payment_method);
    }
}