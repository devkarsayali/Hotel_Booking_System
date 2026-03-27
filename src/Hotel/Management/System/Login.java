package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField textField1;
    JPasswordField passwordField1;
    JButton b1, b2;

    Login() {
        // Panel setup
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 875, 490);
        panel.setBackground(new Color(3, 45, 48));
        panel.setLayout(null);
        add(panel);

        // Label for Login Form
        JLabel label3 = new JLabel("LOGIN FORM");
        label3.setBounds(150, 20, 150, 50);
        label3.setFont(new Font("Tahoma", Font.BOLD, 15));
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        // Username Label
        JLabel label1 = new JLabel("Username");
        label1.setBounds(40, 70, 100, 30);
        label1.setFont(new Font("Tahoma", Font.BOLD, 16));
        label1.setForeground(Color.WHITE);
        panel.add(label1);

        // Password Label
        JLabel label2 = new JLabel("Password");
        label2.setBounds(40, 120, 100, 30);
        label2.setFont(new Font("Tahoma", Font.BOLD, 16));
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        // Username TextField
        textField1 = new JTextField();
        textField1.setBounds(150, 70, 150, 30);
        textField1.setForeground(Color.WHITE);
        textField1.setFont(new Font("Tahoma", Font.PLAIN, 15));
        textField1.setBackground(new Color(26, 104, 110));
        panel.add(textField1);

        // Password Field
        passwordField1 = new JPasswordField();
        passwordField1.setBounds(150, 120, 150, 30);
        passwordField1.setBackground(new Color(26, 104, 110));
        panel.add(passwordField1);

        // Image Icon
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/OIP (2).jpeg"));
        Image i1 = imageIcon.getImage().getScaledInstance(255, 300, Image.SCALE_DEFAULT);
        JLabel label = new JLabel(new ImageIcon(i1));
        label.setBounds(318, -5, 255, 300);
        panel.add(label);

        // Login Button
        b1 = new JButton("Login");
        b1.setBounds(40, 180, 120, 30);
        b1.setFont(new Font("serif", Font.BOLD, 15));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);

        // Cancel Button
        JButton btnCan = new JButton("Cancel");
        btnCan.setBounds(180, 180, 120, 30);
        btnCan.setBackground(Color.BLACK);
        btnCan.setForeground(Color.WHITE);
        btnCan.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(btnCan);
        btnCan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == btnCan) {
                    new Home(); // Assuming you have a Home class
                }
            }
        });

        // Frame settings
        getContentPane().setBackgrouznd(new Color(3, 45, 48));
        setUndecorated(true);
        setLocation(400, 270);
        setLayout(null);
        setSize(600, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                con c = new con();
                String user = textField1.getText();
                String pass = new String(passwordField1.getPassword());

                String q = "select * from login where username = '" + user + "' and password = '" + pass + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()) {
                    new Dashboard(); // Assuming Dashboard class exists
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == b2) {
            new Home(); // Assuming Home class exists
        }
        this.setVisible(false);
    }

    public static void main(String[] args) {
        new Login();
    }
}