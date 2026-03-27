package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login2 extends JFrame implements ActionListener {
    JTextField textField1;

    JPasswordField passwordField1;
    JButton b1,b2;

    Login2(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,875,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        JLabel label3 = new JLabel("LOGIN FORM");
        label3.setBounds(150,20,150,50);
        label3.setFont(new Font("Tahoma",Font.BOLD,15));
        label3.setForeground(Color.WHITE);
        panel.add(label3);

        JLabel label1 = new JLabel("Username");
        label1.setBounds(40,70,100,30);
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        label1.setForeground(Color.WHITE);
        panel.add(label1);

        JLabel label2 = new JLabel("Password");
        label2.setBounds(40,120,100,30);
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        label2.setForeground(Color.WHITE);
        panel.add(label2);

        textField1 =new JTextField();
        textField1.setBounds(150,70,150,30);
        textField1.setForeground(Color.WHITE);
        textField1.setFont(new Font("Tahoma",Font.PLAIN,15));
        textField1.setBackground(new Color(26,104,110));
        panel.add(textField1);

        passwordField1 =new JPasswordField();
        passwordField1.setBounds(150,120,150,30);
        passwordField1.setBackground(Color.WHITE);
        passwordField1.setBackground(new Color(26,104,110));
        panel.add(passwordField1);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/OIP (2).jpeg"));
        Image i1 = imageIcon.getImage().getScaledInstance(255,300,Image.SCALE_DEFAULT);
        JLabel label = new JLabel(imageIcon);
        label.setBounds(318,-5,255,300);
        panel. add(label);

        b1 = new JButton("Login");
        b1.setBounds(40,180,120,30);
        b1.setFont(new Font("serif",Font.BOLD,15));
        b1.setBackground(Color.BLACK);
        b1.setBackground(Color.WHITE);
        b1.addActionListener(this);
        panel.add(b1);



        JButton btnCan = new JButton("Cancel");
        btnCan.setBounds(180,180,120,30);
        btnCan.setBackground(Color.BLACK);
        btnCan.setBackground(Color.WHITE);
        btnCan.setFont(new Font("serif",Font.BOLD,15));
        panel.add(btnCan);
        btnCan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {


                }catch (Exception E){
                    E.printStackTrace();
                }
                if (e.getSource()==btnCan){
                    new Dashboard();
                }
            }
        });

        getContentPane().setBackground(new Color(3,45,48));
        setUndecorated(true);
        setLocation(400,270);
        setLayout(null);
        setSize(600,300);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1){

            try {
                con c =new con();
                String user = textField1.getText();
                String pass = passwordField1.getText();

                String q ="select * from login2 where user_name = '"+user+"' and password = '"+pass+"'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()){
                    new Admin();
                    setVisible(false);

                }else {
                    JOptionPane.showMessageDialog(null,"Invalid");
                }
            }catch (Exception E){
                E.printStackTrace();
            }

        } else  {
            new Dashboard();

        }

        setVisible(false);

    }



    public static void main(String[] args) {
        new Login2();

    }
}
