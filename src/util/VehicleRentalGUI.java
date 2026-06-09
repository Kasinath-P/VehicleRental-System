package util;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import dao.*;
import model.*;

public class VehicleRentalGUI extends JFrame {
    
    private JTabbedPane tabbedPane;
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private CustomerDAO customerDAO = new CustomerDAO();
    private BookingDAO bookingDAO = new BookingDAO();
    private PaymentDAO paymentDAO = new PaymentDAO();
    private BookingService service = new BookingService();

    public VehicleRentalGUI() {
        setTitle("Vehicle Rental System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create tabled pane
        
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Vehicles", createVehiclePanel());
        tabbedPane.addTab("Customers", createCustomerPanel());
        tabbedPane.addTab("Bookings", createBookingPanel());
        tabbedPane.addTab("Payments", createPaymentPanel());
        tabbedPane.addTab("Reports", createReportsPanel());

        add(tabbedPane);
        setVisible(true);
    }

    // ============ VEHICLE PANEL ============
    private JPanel createVehiclePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Vehicle"));
        inputPanel.setBackground(new Color(240, 240, 240));

        JLabel brandLabel = new JLabel("Brand:");
        JTextField brandField = new JTextField();
        
        JLabel modelLabel = new JLabel("Model:");
        JTextField modelField = new JTextField();
        
        JLabel typeLabel = new JLabel("Type:");
        JTextField typeField = new JTextField();
        
        JLabel rateLabel = new JLabel("Rate/Day (₹):");
        JTextField rateField = new JTextField();

        JButton addBtn = new JButton("Add Vehicle");
        JButton refreshBtn = new JButton("Refresh List");

        inputPanel.add(brandLabel);
        inputPanel.add(brandField);
        inputPanel.add(modelLabel);
        inputPanel.add(modelField);
        inputPanel.add(typeLabel);
        inputPanel.add(typeField);
        inputPanel.add(rateLabel);
        inputPanel.add(rateField);
        inputPanel.add(addBtn);
        inputPanel.add(refreshBtn);

        // Table Panel
        String[] columns = {"ID", "Brand", "Model", "Type", "Rate", "Available"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Add Button Action
        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String brand = brandField.getText();
                    String model = modelField.getText();
                    String type = typeField.getText();
                    double rate = Double.parseDouble(rateField.getText());

                    if (vehicleDAO.addVehicle(brand, model, type, rate)) {
                        JOptionPane.showMessageDialog(panel, "✓ Vehicle added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        brandField.setText("");
                        modelField.setText("");
                        typeField.setText("");
                        rateField.setText("");
                        refreshVehicleTable(tableModel);
                    } else {
                        JOptionPane.showMessageDialog(panel, "❌ Error adding vehicle!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "❌ Invalid rate!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Refresh Button Action
        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshVehicleTable(tableModel);
            }
        });

        // Load initial data
        refreshVehicleTable(tableModel);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void refreshVehicleTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Vehicle> vehicles = vehicleDAO.getAllVehicles();
        for (Vehicle v : vehicles) {
            Object[] row = {v.vehicle_id, v.brand, v.model, v.vehicle_type, v.rate_per_day, 
                           v.is_available ? "Yes" : "No"};
            tableModel.addRow(row);
        }
    }

    // ============ CUSTOMER PANEL ============
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Customer"));
        inputPanel.setBackground(new Color(240, 240, 240));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();
        
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JButton addBtn = new JButton("Add Customer");
        JButton refreshBtn = new JButton("Refresh List");

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(phoneLabel);
        inputPanel.add(phoneField);
        inputPanel.add(emailLabel);
        inputPanel.add(emailField);
        inputPanel.add(new JLabel());
        inputPanel.add(new JLabel());
        inputPanel.add(addBtn);
        inputPanel.add(refreshBtn);

        String[] columns = {"ID", "Name", "Phone", "Email"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String phone = phoneField.getText();
                String email = emailField.getText();

                if (customerDAO.addCustomer(name, phone, email)) {
                    JOptionPane.showMessageDialog(panel, "✓ Customer added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    nameField.setText("");
                    phoneField.setText("");
                    emailField.setText("");
                    refreshCustomerTable(tableModel);
                } else {
                    JOptionPane.showMessageDialog(panel, "❌ Error adding customer!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshCustomerTable(tableModel);
            }
        });

        refreshCustomerTable(tableModel);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void refreshCustomerTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Customer> customers = customerDAO.getAllCustomers();
        for (Customer c : customers) {
            Object[] row = {c.customer_id, c.customer_name, c.phone_number, c.email_address};
            tableModel.addRow(row);
        }
    }

    // ============ BOOKING PANEL ============
    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Create Booking"));
        inputPanel.setBackground(new Color(240, 240, 240));

        JLabel custLabel = new JLabel("Customer ID:");
        JTextField custField = new JTextField();
        
        JLabel vehLabel = new JLabel("Vehicle ID:");
        JTextField vehField = new JTextField();
        
        JLabel startLabel = new JLabel("Start Date (YYYY-MM-DD):");
        JTextField startField = new JTextField();
        
        JLabel endLabel = new JLabel("End Date (YYYY-MM-DD):");
        JTextField endField = new JTextField();

        JButton createBtn = new JButton("Create Booking");
        JButton refreshBtn = new JButton("Refresh List");

        inputPanel.add(custLabel);
        inputPanel.add(custField);
        inputPanel.add(vehLabel);
        inputPanel.add(vehField);
        inputPanel.add(startLabel);
        inputPanel.add(startField);
        inputPanel.add(endLabel);
        inputPanel.add(endField);
        inputPanel.add(createBtn);
        inputPanel.add(refreshBtn);

        String[] columns = {"ID", "Customer", "Vehicle", "From", "To", "Days", "Charge", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        createBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int custId = Integer.parseInt(custField.getText());
                    int vehId = Integer.parseInt(vehField.getText());
                    String start = startField.getText();
                    String end = endField.getText();

                    if (!vehicleDAO.isVehicleAvailable(vehId)) {
                        JOptionPane.showMessageDialog(panel, "❌ Vehicle not available!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!service.validateDates(start, end)) {
                        JOptionPane.showMessageDialog(panel, "❌ Invalid dates!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int days = service.calculateDays(start, end);
                    double rate = vehicleDAO.getVehicleRate(vehId);
                    double charge = service.calculateRentalCharge(days, rate);

                    if (bookingDAO.createBooking(custId, vehId, start, end, days, charge)) {
                        vehicleDAO.updateAvailability(vehId, false);
                        JOptionPane.showMessageDialog(panel, "✓ Booking created!\nCharge: ₹" + charge, "Success", JOptionPane.INFORMATION_MESSAGE);
                        custField.setText("");
                        vehField.setText("");
                        startField.setText("");
                        endField.setText("");
                        refreshBookingTable(tableModel);
                    } else {
                        JOptionPane.showMessageDialog(panel, "❌ Error creating booking!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "❌ Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshBookingTable(tableModel);
            }
        });

        refreshBookingTable(tableModel);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void refreshBookingTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Booking> bookings = bookingDAO.getAllBookings();
        for (Booking b : bookings) {
            Object[] row = {b.booking_id, b.customer_id, b.vehicle_id, b.start_date, b.end_date, 
                           b.total_days, "₹" + b.rental_charge, b.booking_status};
            tableModel.addRow(row);
        }
    }

    // ============ PAYMENT PANEL ============
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Record Payment"));
        inputPanel.setBackground(new Color(240, 240, 240));

        JLabel bookingLabel = new JLabel("Booking ID:");
        JTextField bookingField = new JTextField();
        
        JLabel amountLabel = new JLabel("Amount (₹):");
        JTextField amountField = new JTextField();
        
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField();
        
        JLabel methodLabel = new JLabel("Method (CASH/CARD):");
        JTextField methodField = new JTextField();

        JButton addBtn = new JButton("Record Payment");
        JButton refreshBtn = new JButton("Refresh List");

        inputPanel.add(bookingLabel);
        inputPanel.add(bookingField);
        inputPanel.add(amountLabel);
        inputPanel.add(amountField);
        inputPanel.add(dateLabel);
        inputPanel.add(dateField);
        inputPanel.add(methodLabel);
        inputPanel.add(methodField);
        inputPanel.add(addBtn);
        inputPanel.add(refreshBtn);

        String[] columns = {"ID", "Booking", "Amount", "Date", "Method"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int bookingId = Integer.parseInt(bookingField.getText());
                    double amount = Double.parseDouble(amountField.getText());
                    String date = dateField.getText();
                    String method = methodField.getText();

                    if (paymentDAO.addPayment(bookingId, amount, date, method)) {
                        JOptionPane.showMessageDialog(panel, "✓ Payment recorded!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        bookingField.setText("");
                        amountField.setText("");
                        dateField.setText("");
                        methodField.setText("");
                        refreshPaymentTable(tableModel);
                    } else {
                        JOptionPane.showMessageDialog(panel, "❌ Error recording payment!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "❌ Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        refreshBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshPaymentTable(tableModel);
            }
        });

        refreshPaymentTable(tableModel);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void refreshPaymentTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Payment> payments = paymentDAO.getAllPayments();
        for (Payment p : payments) {
            Object[] row = {p.payment_id, p.booking_id, "₹" + p.amount, p.payment_date, p.payment_method};
            tableModel.addRow(row);
        }
    }

    // ============ REPORTS PANEL ============
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton mostRentedBtn = new JButton("Most Rented Vehicles");
        JButton revenueBtn = new JButton("Total Revenue");
        
        buttonPanel.add(mostRentedBtn);
        buttonPanel.add(revenueBtn);
        
        JTextArea reportArea = new JTextArea(15, 50);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(reportArea);
        
        mostRentedBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reportArea.setText("");
                reportArea.append("=== MOST RENTED VEHICLES ===\n\n");
                
                List<Booking> bookings = bookingDAO.getAllBookings();
                java.util.Map<Integer, Integer> vehicleCount = new java.util.HashMap<>();
                
                for (Booking b : bookings) {
                    vehicleCount.put(b.vehicle_id, vehicleCount.getOrDefault(b.vehicle_id, 0) + 1);
                }
                
                vehicleCount.entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .forEach(entry -> {
                        Vehicle v = vehicleDAO.getVehicleById(entry.getKey());
                        if (v != null) {
                            reportArea.append("Vehicle: " + v.brand + " " + v.model + "\n");
                            reportArea.append("Times Rented: " + entry.getValue() + "\n\n");
                        }
                    });
            }
        });
        
        revenueBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reportArea.setText("");
                reportArea.append("=== REVENUE REPORT ===\n\n");
                
                double revenue = paymentDAO.getTotalRevenue();
                int count = paymentDAO.getTotalPayments();
                
                reportArea.append("Total Payments: " + count + "\n");
                reportArea.append("Total Revenue: ₹" + revenue + "\n");
            }
        });
        
        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    public static void main(String[] args) {
        // This will now call the login page automatically
        // Here not calling the main because we are running the main from the login page
    }
}
