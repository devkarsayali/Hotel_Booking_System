package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDriver extends JFrame implements ActionListener {
    JTextField nameText,ageText,carCText,carNText,locText;
    JComboBox ComboBox,ComboBox1;
    JButton add,back;

    AddDriver(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,875,490);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);
        JLabel label = new JLabel("ADD DRIVERS");
        label.setBounds(200,10,200,22);
        label.setFont(new Font("Tahoma", Font.BOLD,24));
        label.setForeground(Color.WHITE);
        panel.add(label);

        JLabel name = new JLabel("NAME");
        name.setBounds(64,70,102,22);
        name.setFont(new Font("Tahoma",Font.BOLD,14));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,70,156,20);
        nameText.setBackground(new Color(16,108,115));
        nameText.setFont(new Font("Tahoma",Font.PLAIN,14));
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);

        JLabel Age = new JLabel("AGE");
        Age.setBounds(64,110,102,22);
        Age.setFont(new Font("Tahoma",Font.BOLD,14));
        Age.setForeground(Color.WHITE);
        panel.add(Age);
        ageText = new JTextField();
        ageText.setBounds(200,110,156,20);
        ageText.setBackground(new Color(16,108,115));
        ageText.setFont(new Font("Tahoma",Font.PLAIN,14));
        ageText.setForeground(Color.WHITE);
        panel.add(ageText);

        JLabel gender = new JLabel("GENDER");
        gender.setBounds(64,150,102,22);
        gender.setFont(new Font("Tahoma",Font.BOLD,14));
        gender.setForeground(Color.WHITE);
        panel.add(gender);
        ComboBox =  new JComboBox(new String[]{"MALE","FEMALE"});
        ComboBox.setBounds(200,150,154,20);
        ComboBox.setFont(new Font("Tahoma",Font.PLAIN,14));
        ComboBox.setForeground(Color.WHITE);
        ComboBox.setBackground(new Color(16,108,115));
        panel.add(ComboBox);

        JLabel carC = new JLabel("CAR COMPANY ");
        carC.setBounds(64,190,120,22);
        carC.setFont(new Font("Tahoma",Font.BOLD,14));
        carC.setForeground(Color.WHITE);
        panel.add(carC);
        carCText = new JTextField();
        carCText.setBounds(200,190,156,20);
        carCText.setBackground(new Color(16,108,115));
        carCText.setFont(new Font("Tahoma",Font.PLAIN,14));
        carCText.setForeground(Color.WHITE);
        panel.add(carCText);

        JLabel carN = new JLabel("CAR NAME ");
        carN.setBounds(64,230,102,22);
        carN.setFont(new Font("Tahoma",Font.BOLD,14));
        carN.setForeground(Color.WHITE);
        panel.add(carN);
        carNText = new JTextField();
        carNText.setBounds(200,230,156,20);
        carNText.setBackground(new Color(16,108,115));
        carNText.setFont(new Font("Tahoma",Font.PLAIN,14));
        carNText.setForeground(Color.WHITE);
        panel.add(carNText);

        JLabel available = new JLabel("AVAILABLE");
        available.setBounds(64,270,102,22);
        available.setFont(new Font("Tahoma",Font.BOLD,14));
        available.setForeground(Color.WHITE);
        panel.add(available);
        ComboBox1 =  new JComboBox(new String[]{"YES","NO"});
        ComboBox1.setBounds(200,270,154,20);
        ComboBox1.setFont(new Font("Tahoma",Font.PLAIN,14));
        ComboBox1.setForeground(Color.WHITE);
        ComboBox1.setBackground(new Color(16,108,115));
        panel.add(ComboBox1);

        JLabel loc = new JLabel("LOCATION");
        loc.setBounds(64,310,102,22);
        loc.setFont(new Font("Tahoma",Font.BOLD,14));
        loc.setForeground(Color.WHITE);
        panel.add(loc);
        locText = new JTextField();
        locText.setBounds(200,310,156,20);
        locText.setBackground(new Color(16,108,115));
        locText.setFont(new Font("Tahoma",Font.PLAIN,14));
        locText.setForeground(Color.WHITE);
        panel.add(locText);

        add = new JButton("Add");
        add.setBounds(64,380,111,33);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("Back");
        back.setBounds(200,380,111,33);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);


        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(500,60,300,300);
        panel.add(label1);


        setUndecorated(true);
        setLocation(600,200);
        setLayout(null);
        setSize(885,500);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String name = nameText.getText();
            String age = ageText.getText();
            String gender = (String) ComboBox.getSelectedItem();
            String company = carCText.getText();
            String carname = carNText.getText();
            String available = (String) ComboBox1.getSelectedItem();
            String location = locText.getText();

            try{
                con c = new con();
                String q = "insert into driver values('"+name+"','"+age+"','"+gender+"','"+company+"','"+carname+"','"+available+"','"+location+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Driver Added");
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }
        }else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new AddDriver();
    }
}
