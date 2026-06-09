package util;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel errorLabel;

    public LoginPage() {
        setTitle("Vehicle Rental System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Title
        JLabel titleLabel = new JLabel("Vehicle Rental System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);

        JLabel subtitleLabel = new JLabel("Login");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(subtitleLabel);

        mainPanel.add(Box.createVerticalStrut(30));

        // Username Panel
        JPanel usernamePanel = new JPanel(new BorderLayout());
        usernamePanel.setBackground(new Color(240, 240, 240));
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
        usernameField.setPreferredSize(new Dimension(250, 35));
        usernamePanel.add(usernameLabel, BorderLayout.WEST);
        usernamePanel.add(usernameField, BorderLayout.CENTER);
        mainPanel.add(usernamePanel);

        mainPanel.add(Box.createVerticalStrut(15));

        // Password Panel
        JPanel passwordPanel = new JPanel(new BorderLayout());
        passwordPanel.setBackground(new Color(240, 240, 240));
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
        passwordField.setPreferredSize(new Dimension(250, 35));
        passwordPanel.add(passwordLabel, BorderLayout.WEST);
        passwordPanel.add(passwordField, BorderLayout.CENTER);
        mainPanel.add(passwordPanel);

        mainPanel.add(Box.createVerticalStrut(20));

        // Error Label
        errorLabel = new JLabel("");
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        errorLabel.setForeground(Color.RED);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(errorLabel);

        mainPanel.add(Box.createVerticalStrut(15));

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));

        JButton loginBtn = new JButton("Login");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 12));
        loginBtn.setPreferredSize(new Dimension(100, 35));
        loginBtn.setBackground(new Color(52, 152, 219));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton clearBtn = new JButton("Clear");
        clearBtn.setFont(new Font("Arial", Font.BOLD, 12));
        clearBtn.setPreferredSize(new Dimension(100, 35));
        clearBtn.setBackground(new Color(200, 200, 200));
        clearBtn.setForeground(Color.BLACK);
        clearBtn.setFocusPainted(false);
        clearBtn.setBorderPainted(false);
        clearBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        buttonPanel.add(loginBtn);
        buttonPanel.add(clearBtn);
        mainPanel.add(buttonPanel);

        // Demo Credentials Label
        mainPanel.add(Box.createVerticalStrut(20));
        JLabel demoLabel = new JLabel("Demo: Username: admin | Password: admin123");
        demoLabel.setFont(new Font("Arial", Font.ITALIC, 10));
        demoLabel.setForeground(new Color(100, 100, 100));
        demoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(demoLabel);

        // Login Button Action
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validateLogin();
            }
        });

        // Clear Button Action
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usernameField.setText("");
                passwordField.setText("");
                errorLabel.setText("");
            }
        });

        // Allow login on Enter key
        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                validateLogin();
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    // Validate Login Credentials
    private void validateLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Simple validation (hardcoded for demo)
        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("❌ Please enter both username and password!");
            return;
        }

        // Check credentials
        if (username.equals("admin") && password.equals("admin123")) {
            errorLabel.setText("");
            JOptionPane.showMessageDialog(this, 
                "✓ Login Successful!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Close login page and open main GUI
            dispose();
            DBConnection.getConnection();
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    new VehicleRentalGUI();
                }
            });
        } else {
            errorLabel.setText("❌ Invalid username or password!");
            passwordField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginPage();
            }
        });
    }
}