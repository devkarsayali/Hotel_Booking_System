package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Addemp extends JFrame implements ActionListener {

    JTextField  idText,nameText, ageText, salaryText, phoneText, aadharText, emailText, updateText;
    JRadioButton radioButtonM, radioButtonF;
    JComboBox<String> comboBox;
    JButton add, back,check;

    Addemp() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setLayout(null);
        panel.setBackground(new Color(3, 45, 48));
        add(panel);

        JLabel idLabel = new JLabel("ID");
        idLabel.setBounds(60, 30, 150, 27);
        idLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        idLabel.setForeground(Color.WHITE);
        panel.add(idLabel);

        idText = new JTextField();
        idText.setBounds(200, 30, 150, 27);
        idText.setBackground(new Color(16, 108, 115));
        idText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        idText.setForeground(Color.WHITE);
        panel.add(idText);

        JLabel nameLabel = new JLabel("NAME");
        nameLabel.setBounds(60, 80, 150, 27);
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        nameLabel.setForeground(Color.WHITE);
        panel.add(nameLabel);

        nameText = new JTextField();
        nameText.setBounds(200, 80, 150, 27);
        nameText.setBackground(new Color(16, 108, 115));
        nameText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);

        JLabel ageLabel = new JLabel("AGE");
        ageLabel.setBounds(60, 130, 150, 27);
        ageLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        ageLabel.setForeground(Color.WHITE);
        panel.add(ageLabel);

        ageText = new JTextField();
        ageText.setBounds(200, 130, 150, 27);
        ageText.setBackground(new Color(16, 108, 115));
        ageText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        ageText.setForeground(Color.WHITE);
        panel.add(ageText);

        JLabel genderLabel = new JLabel("GENDER");
        genderLabel.setBounds(60, 180, 150, 27);
        genderLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        genderLabel.setForeground(Color.WHITE);
        panel.add(genderLabel);

        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(200, 180, 70, 27);
        radioButtonM.setBackground(new Color(3, 45, 48));
        radioButtonM.setFont(new Font("Tahoma", Font.PLAIN, 14));
        radioButtonM.setForeground(Color.WHITE);
        panel.add(radioButtonM);

        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(280, 180, 100, 27);
        radioButtonF.setBackground(new Color(3, 45, 48));
        radioButtonF.setFont(new Font("Tahoma", Font.PLAIN, 14));
        radioButtonF.setForeground(Color.WHITE);
        panel.add(radioButtonF);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(radioButtonM);
        genderGroup.add(radioButtonF);

        JLabel jobLabel = new JLabel("JOB");
        jobLabel.setBounds(60, 230, 150, 27);
        jobLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        jobLabel.setForeground(Color.WHITE);
        panel.add(jobLabel);

        comboBox = new JComboBox<>(new String[]{"Front Desk", "House Keeping", "Kitchen Staff", "Room Service", "Manager", "Accountant", "Chef"});
        comboBox.setBounds(200, 230, 150, 30);
        comboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        comboBox.setForeground(Color.WHITE);
        comboBox.setBackground(new Color(16, 108, 115));
        panel.add(comboBox);

        JLabel salaryLabel = new JLabel("SALARY");
        salaryLabel.setBounds(60, 280, 150, 27);
        salaryLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        salaryLabel.setForeground(Color.WHITE);
        panel.add(salaryLabel);

        salaryText = new JTextField();
        salaryText.setBounds(200, 280, 150, 27);
        salaryText.setBackground(new Color(16, 108, 115));
        salaryText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        salaryText.setForeground(Color.WHITE);
        panel.add(salaryText);

        JLabel phoneLabel = new JLabel("PHONE");
        phoneLabel.setBounds(60, 330, 150, 27);
        phoneLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        phoneLabel.setForeground(Color.WHITE);
        panel.add(phoneLabel);

        phoneText = new JTextField();
        phoneText.setBounds(200, 330, 150, 27);
        phoneText.setBackground(new Color(16, 108, 115));
        phoneText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        phoneText.setForeground(Color.WHITE);
        phoneText.setInputVerifier(new InputVerifier() {
            @Override
            public boolean verify(JComponent input) {
                String text = ((JTextField) input).getText();
                if (text.matches("\\d{10}")) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(input, "Please enter a valid 10-digit phone number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            }
        });
        panel.add(phoneText);

        JLabel aadharLabel = new JLabel("AADHAR");
        aadharLabel.setBounds(60, 380, 150, 27);
        aadharLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        aadharLabel.setForeground(Color.WHITE);
        panel.add(aadharLabel);

        aadharText = new JTextField();
        aadharText.setBounds(200, 380, 150, 27);
        aadharText.setBackground(new Color(16, 108, 115));
        aadharText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        aadharText.setForeground(Color.WHITE);
        aadharText.setInputVerifier(new InputVerifier() {
            @Override
            public boolean verify(JComponent input) {
                String text = ((JTextField) input).getText();
                if (text.matches("\\d{12}")) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(input, "Please enter a valid 12-digit Aadhar number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            }
        });
        panel.add(aadharText);

        JLabel emailLabel = new JLabel("EMAIL");
        emailLabel.setBounds(60, 430, 150, 27);
        emailLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel);

        emailText = new JTextField();
        emailText.setBounds(200, 430, 150, 27);
        emailText.setBackground(new Color(16, 108, 115));
        emailText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        emailText.setForeground(Color.WHITE);
        emailText.setInputVerifier(new InputVerifier() {
            @Override
            public boolean verify(JComponent input) {
                String text = ((JTextField) input).getText();
                String regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
                if (text.matches(regex)) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(input, "Invalid email address. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            }
        });
        panel.add(emailText);

        JLabel titleLabel = new JLabel("ADD EMPLOYEE DETAILS");
        titleLabel.setBounds(450, 24, 445, 35);
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);

        add = new JButton("Add");
        add.setBounds(60, 490, 100, 30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("Back");
        back.setBounds(200, 490, 100, 30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        updateText = new JTextField();
        updateText.setBounds(200, 380, 150, 27);
        updateText.setBackground(new Color(16, 108, 115));
        updateText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        updateText.setForeground(Color.WHITE);
        panel.add(updateText);

        JButton update = new JButton("Update");
        update.setBounds(340, 490, 100, 30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    con C = new con();
                    String phone = phoneText.getText();
                    String email = emailText.getText();
                    String salary = salaryText.getText(); // Get the salary from the text field

                    // Update query now includes the salary
                    C.statement.executeUpdate("UPDATE employee SET phone='" + phone + "', email='" + email + "', salary='" + salary + "' WHERE id='" + idText.getText() + "'");
                    JOptionPane.showMessageDialog(null, "Updated Successfully");
                    setVisible(false);
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(480, 490, 100, 30);
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idText.getText(); // Get the ID from the text field
                String q = "SELECT * FROM employee WHERE id = '" + id + "'"; // Correct SQL query to use ID
                try {
                    con c = new con();
                    ResultSet resultSet = c.statement.executeQuery(q);

                    if (resultSet.next()) { // Check if there is a result
                        // Populate the fields with the retrieved data
                        nameText.setText(resultSet.getString("name"));
                        ageText.setText(resultSet.getString("age"));
                        salaryText.setText(resultSet.getString("salary"));
                        phoneText.setText(resultSet.getString("phone"));
                        aadharText.setText(resultSet.getString("aadhar"));
                        emailText.setText(resultSet.getString("email"));
                        String gender = resultSet.getString("gender");
                        if ("Male".equalsIgnoreCase(gender)) {
                            radioButtonM.setSelected(true);
                        } else {
                            radioButtonF.setSelected(true);
                        }
                        comboBox.setSelectedItem(resultSet.getString("job"));
                    } else {
                        JOptionPane.showMessageDialog(null, "No employee found with that ID.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image image = imageIcon.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(500, 100, 300, 300);
        panel.add(label);

        setUndecorated(true);
        setLocation(600, 100);
        setLayout(null);
        setSize(900, 600);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            String id = idText.getText();
            String name = nameText.getText();
            String age = ageText.getText();
            String salary = salaryText.getText();
            String phone = phoneText.getText();
            String email = emailText.getText();
            String aadhar = aadharText.getText();
            String job = (String) comboBox.getSelectedItem();
            String gender = null;
            if (radioButtonM.isSelected()) {
                gender = "Male";
            } else if (radioButtonF.isSelected()) {
                gender = "Female";
            }

            try {
                con c = new con();
                String q = "INSERT INTO employee VALUES( '" + id + "','" + name + "','" + age + "','" + gender + "','" + job + "','" + salary + "','" + phone + "','" + email + "','" + aadhar + "')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Employee Added");
                setVisible(false);
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Addemp();
    }
}