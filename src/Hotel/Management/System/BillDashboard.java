package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BillDashboard extends JFrame {
    BillDashboard(String customerId) {
        setTitle("Hotel Bill");
        setUndecorated(true);
        setSize(600, 400);
        setLocation(500, 200);
        setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 590, 360);
        panel.setBackground(Color.WHITE); // Set background to white
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("HOTEL BILL");
        label.setBounds(200, 20, 200, 30);
        label.setFont(new Font("Tahoma", Font.BOLD, 18));
        label.setForeground(new Color(3, 45, 48)); // Set text color to dark
        panel.add(label);

        JTextArea billArea = new JTextArea();
        billArea.setBounds(30, 60, 530, 200);
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        billArea.setEditable(false);
        billArea.setBackground(Color.WHITE); // Match the panel background
        billArea.setForeground(Color.BLACK); // Set text color to black
        billArea.setLineWrap(true); // Enable line wrapping
        billArea.setWrapStyleWord(true); // Wrap at word boundaries
        panel.add(billArea);

        JButton resetButton = new JButton("Reset");
        resetButton.setBounds(30, 280, 120, 30);
        resetButton.setForeground(Color.WHITE);
        resetButton.setBackground(Color.BLACK); // Set button color
        panel.add(resetButton);
        resetButton.addActionListener(e -> billArea.setText("")); // Clear the bill area

        // Fetch and display the bill details
        try {
            con c = new con();
            // Updated SQL query to include room price and check-in time
            ResultSet resultSet = c.statement.executeQuery("SELECT c.*, r.price, c.checkintime FROM customer1 c JOIN room r ON c.room = r.roomnumber WHERE c.number = '" + customerId + "'");
            if (resultSet.next()) {
                StringBuilder billDetails = new StringBuilder();
                billDetails.append(String.format("%-20s: %s\n", "Customer ID", resultSet.getString("number")));
                billDetails.append(String.format("%-20s: %s\n", "Customer Name", resultSet.getString("name")));
                billDetails.append(String.format("%-20s: %s\n", "Gender", resultSet.getString("gender")));
                billDetails.append(String.format("%-20s: %s\n", "Country", resultSet.getString("country")));
                billDetails.append(String.format("%-20s: %s\n", "Room Number", resultSet.getString("room")));
                billDetails.append(String.format("%-20s: %s\n", "Room Price", resultSet.getString("price")));
                billDetails.append(String.format("%-20s: %s\n", "Check-In Time", resultSet.getString("checkintime")));

                // Calculate Pending Amount
                double roomPrice = resultSet.getDouble("price");


                // Get current date and time for Check-Out Time
                String checkOutTime = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
                billDetails.append(String.format("%-20s: %s\n", "Check-Out Time", checkOutTime));

                // Calculate Total Amount
                double totalAmount = roomPrice; // You can add additional charges if needed
                billDetails.append(String.format("%-20s: %.2f\n", "Total Amount", totalAmount));


                billDetails.append("Thank you for choosing our hotel!\n");

                billArea.setText(billDetails.toString());
            } else {
                JOptionPane.showMessageDialog(null, "No data found for Customer ID: " + customerId, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching bill details: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

        // Back Button
        JButton backButton = new JButton("Back");
        backButton.setBounds(450, 280, 120, 30);
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(Color.BLACK); // Set button color
        panel.add(backButton);
        backButton.addActionListener(e -> {
            new CheckOut(); // Open the CheckOut form
            dispose(); // Close the current BillDashboard window
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        // Example usage, replace with a valid customer ID for testing
        new BillDashboard("C001"); // Replace "C001" with an actual customer ID for testing
    }
}