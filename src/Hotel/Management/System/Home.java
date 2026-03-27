package Hotel.Management.System;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Home extends JFrame implements ActionListener{
    JLabel l1;
    JButton b1;
    public Home() {

        setSize(4000,3001);
        setLayout(null);
        setLocation(0,0);

        l1 = new JLabel("");
        b1 = new JButton("Login");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/wp3598832.jpg"));
        Image i3 = i1.getImage().getScaledInstance(2000, 1100,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i3);

        l1 = new JLabel(i2);
        JLabel lid=new JLabel("HOTEL BOOKING  SYSTEM");
        lid.setBounds(40,20,800,110);
        lid.setFont(new Font("Algerian",Font.PLAIN,60));
        lid.setForeground(Color.WHITE);
        l1.add(lid);

        b1.setBounds(1250,700,120,30);
        b1.setFont(new Font("serif",Font.BOLD,15));
        l1.setBounds(0, 0, 1950, 1090);
        l1.add(b1);
        add(l1);
        b1.addActionListener(this);
        setVisible(true);


    }

    public void actionPerformed(ActionEvent e){

        if (e.getSource()==b1){
            new Login();

        }

    }
    public static void main(String[] args) {
        new Home();


    }
}