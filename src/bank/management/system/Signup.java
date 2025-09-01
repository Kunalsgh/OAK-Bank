package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class Signup extends JFrame implements ActionListener {

    // Labels
    JLabel formNumberLabel, sectionTitleLabel;
    JLabel nameLabel, fatherNameLabel, dobLabel, genderLabel;
    JLabel emailLabel, maritalStatusLabel, addressLabel;
    JLabel cityLabel, pinCodeLabel, stateLabel;

    // TextFields
    JTextField nameField, fatherNameField, emailField;
    JTextField addressField, cityField, pinCodeField, stateField;

    // RadioButtons
    JRadioButton maleButton, femaleButton, otherGenderButton;
    JRadioButton marriedButton, unmarriedButton;

    // Date Picker
    JDateChooser dateChooser;

    // Button
    JButton nextButton;

    // Application form number
    String formno;

    Signup() {
        Random ran = new Random();
        long randomNumber = (ran.nextLong() % 9000L) + 1000L;
        formno = "" + Math.abs(randomNumber);

        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 1");

        setLayout(null);

        // Bank Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel logoLabel = new JLabel(new ImageIcon(i2));
        logoLabel.setBounds(20, 0, 100, 100);
        add(logoLabel);

        // Form number and title
        formNumberLabel = new JLabel("APPLICATION FORM NO. " + formno);
        formNumberLabel.setFont(new Font("Raleway", Font.BOLD, 38));
        formNumberLabel.setBounds(140, 20, 600, 40);
        add(formNumberLabel);

        sectionTitleLabel = new JLabel("Personal Details");
        sectionTitleLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        sectionTitleLabel.setBounds(290, 80, 600, 30);
        add(sectionTitleLabel);

        // Name
        nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        nameLabel.setBounds(100, 140, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setFont(new Font("Raleway", Font.BOLD, 14));
        nameField.setBounds(300, 140, 400, 30);
        add(nameField);

        // Father's Name
        fatherNameLabel = new JLabel("Father's Name:");
        fatherNameLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        fatherNameLabel.setBounds(100, 190, 200, 30);
        add(fatherNameLabel);

        fatherNameField = new JTextField();
        fatherNameField.setFont(new Font("Raleway", Font.BOLD, 14));
        fatherNameField.setBounds(300, 190, 400, 30);
        add(fatherNameField);

        // Date of Birth
        dobLabel = new JLabel("Date of Birth:");
        dobLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        dobLabel.setBounds(100, 240, 200, 30);
        add(dobLabel);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105, 105, 105));
        dateChooser.setBounds(300, 240, 400, 30);
        add(dateChooser);

        // Gender
        genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        genderLabel.setBounds(100, 290, 200, 30);
        add(genderLabel);

        maleButton = new JRadioButton("Male");
        maleButton.setFont(new Font("Raleway", Font.BOLD, 14));
        maleButton.setBackground(Color.WHITE);
        maleButton.setBounds(300, 290, 60, 30);
        add(maleButton);

        femaleButton = new JRadioButton("Female");
        femaleButton.setFont(new Font("Raleway", Font.BOLD, 14));
        femaleButton.setBackground(Color.WHITE);
        femaleButton.setBounds(450, 290, 90, 30);
        add(femaleButton);

        otherGenderButton = new JRadioButton("Other");
        otherGenderButton.setFont(new Font("Raleway", Font.BOLD, 14));
        otherGenderButton.setBackground(Color.WHITE);
        otherGenderButton.setBounds(635, 290, 100, 30);
        add(otherGenderButton);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(otherGenderButton);

        // Email
        emailLabel = new JLabel("Email Address:");
        emailLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        emailLabel.setBounds(100, 340, 200, 30);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.BOLD, 14));
        emailField.setBounds(300, 340, 400, 30);
        add(emailField);

        // Marital Status
        maritalStatusLabel = new JLabel("Marital Status:");
        maritalStatusLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        maritalStatusLabel.setBounds(100, 390, 200, 30);
        add(maritalStatusLabel);

        marriedButton = new JRadioButton("Married");
        marriedButton.setFont(new Font("Raleway", Font.BOLD, 14));
        marriedButton.setBackground(Color.WHITE);
        marriedButton.setBounds(300, 390, 100, 30);
        add(marriedButton);

        unmarriedButton = new JRadioButton("Unmarried");
        unmarriedButton.setFont(new Font("Raleway", Font.BOLD, 14));
        unmarriedButton.setBackground(Color.WHITE);
        unmarriedButton.setBounds(450, 390, 100, 30);
        add(unmarriedButton);

        ButtonGroup maritalGroup = new ButtonGroup();
        maritalGroup.add(marriedButton);
        maritalGroup.add(unmarriedButton);

        // Address
        addressLabel = new JLabel("Address:");
        addressLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        addressLabel.setBounds(100, 440, 200, 30);
        add(addressLabel);

        addressField = new JTextField();
        addressField.setFont(new Font("Raleway", Font.BOLD, 14));
        addressField.setBounds(300, 440, 400, 30);
        add(addressField);

        // City
        cityLabel = new JLabel("City:");
        cityLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        cityLabel.setBounds(100, 490, 200, 30);
        add(cityLabel);

        cityField = new JTextField();
        cityField.setFont(new Font("Raleway", Font.BOLD, 14));
        cityField.setBounds(300, 490, 400, 30);
        add(cityField);

        // Pin Code
        pinCodeLabel = new JLabel("Pin Code:");
        pinCodeLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        pinCodeLabel.setBounds(100, 540, 200, 30);
        add(pinCodeLabel);

        pinCodeField = new JTextField();
        pinCodeField.setFont(new Font("Raleway", Font.BOLD, 14));
        pinCodeField.setBounds(300, 540, 400, 30);
        add(pinCodeField);

        // State
        stateLabel = new JLabel("State:");
        stateLabel.setFont(new Font("Raleway", Font.BOLD, 20));
        stateLabel.setBounds(100, 590, 200, 30);
        add(stateLabel);

        stateField = new JTextField();
        stateField.setFont(new Font("Raleway", Font.BOLD, 14));
        stateField.setBounds(300, 590, 400, 30);
        add(stateField);

        // Next Button
        nextButton = new JButton("Next");
        nextButton.setFont(new Font("Raleway", Font.BOLD, 14));
        nextButton.setBackground(Color.BLACK);
        nextButton.setForeground(Color.WHITE);
        nextButton.setBounds(620, 660, 80, 30);
        nextButton.addActionListener(this);
        add(nextButton);

        getContentPane().setBackground(Color.WHITE);
        setSize(750, 750);
        setLocation(400, 60);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String name = nameField.getText();
        String fname = fatherNameField.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if (maleButton.isSelected()) gender = "Male";
        else if (femaleButton.isSelected()) gender = "Female";
        else if (otherGenderButton.isSelected()) gender = "Other";

        String email = emailField.getText();
        String marital = null;
        if (marriedButton.isSelected()) marital = "Married";
        else if (unmarriedButton.isSelected()) marital = "Unmarried";

        String address = addressField.getText();
        String city = cityField.getText();
        String pincode = pinCodeField.getText();
        String state = stateField.getText();

        try {
            if (pincode.equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all the required fields");
            } else {
                Connn c1 = new Connn();
                String q1 = "INSERT INTO signup VALUES('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + pincode + "','" + state + "')";
                c1.s.executeUpdate(q1);

                new SignupTwo(formno).setVisible(true);
                setVisible(false);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
