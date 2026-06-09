package model;

public class Customer {
    public int customer_id;
    public String customer_name;
    public String phone_number;
    public String email_address;

    // Constructor
    public Customer(int customer_id, String customer_name, String phone_number, String email_address) {
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.phone_number = phone_number;
        this.email_address = email_address;
    }

    // Display customer info
    public void display() {
        System.out.println("ID: " + customer_id + " | Name: " + customer_name + 
                         " | Phone: " + phone_number + " | Email: " + email_address);
    }
}