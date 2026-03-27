package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CheckoutDetails extends JFrame {


    CheckoutDetails() {
        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel check_details = new JLabel("CHECK-OUT DETAILS");
        check_details.setBounds(350,0,200,100);
        check_details.setForeground(Color.WHITE);
        check_details.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel.add(check_details);

        JLabel UserId = new JLabel("Customer Id");
        UserId.setBounds(10, 70, 150, 30);
        UserId.setFont(new Font("Tahoma", Font.BOLD, 14));
        UserId.setForeground(Color.WHITE);
        panel.add(UserId);

        JLabel Cusnam = new JLabel(" Name");
        Cusnam.setBounds(140, 70, 150, 30);
        Cusnam.setFont(new Font("Tahoma", Font.BOLD, 14));
        Cusnam.setForeground(Color.WHITE);
        panel.add(Cusnam);

        JLabel gender = new JLabel("Gender");
        gender.setBounds(250, 70, 150, 30);
        gender.setFont(new Font("Tahoma", Font.BOLD, 14));
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        JLabel country = new JLabel("Country");
        country.setBounds(350, 70, 150, 30);
        country.setFont(new Font("Tahoma", Font.BOLD, 14));
        country.setForeground(Color.WHITE);
        panel.add(country);

        JLabel price = new JLabel("Room Price");
        price.setBounds(580, 70, 150, 30);
        price.setFont(new Font("Tahoma", Font.BOLD, 14));
        price.setForeground(Color.WHITE);
        panel.add(price);

        JLabel roomNum = new JLabel("Room Number");
        roomNum.setBounds(460, 70, 150, 30);
        roomNum.setFont(new Font("Tahoma", Font.BOLD, 14));
        roomNum.setForeground(Color.WHITE);
        panel.add(roomNum);

        JLabel checkintime = new JLabel("CI Time");
        checkintime.setBounds(700, 70, 150, 30);
        checkintime.setFont(new Font("Tahoma", Font.BOLD, 14));
        checkintime.setForeground(Color.WHITE);
        panel.add(checkintime);

        JLabel checkouttime = new JLabel("CO Time");
        checkouttime.setBounds(810, 70, 150, 30);
        checkouttime.setFont(new Font("Tahoma", Font.BOLD, 14));
        checkouttime.setForeground(Color.WHITE);
        panel.add(checkouttime);


        // Create a JTable
        JTable table = new JTable();
        table.setBounds(0, 110, 900, 400);
        table.setBackground(new Color(3, 45, 48));
        table.setForeground(Color.WHITE);
        panel.add(table);
        try {

            con c = new con();
            String q = "select * from checkout_details";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        }catch (Exception e ){
            e.printStackTrace();
        }
        JButton back = new JButton("Back");
        back.setBounds(350,510,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setUndecorated(true);
        setLayout(null);
        setSize(900,600);
        setLocation(500,100);
        setVisible(true);
    }
    public static void main(String[] args) {

        new CheckoutDetails();
    }
}
