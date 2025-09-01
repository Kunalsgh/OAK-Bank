package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountTextField;             // TextField for entering deposit amount
    JButton depositButton, backButton;      // Buttons for "Deposit" and "Back"
    JLabel labelInstruction, backgroundLabel;
    String pin;

    Deposit(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");

        // Set background image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm3.jpg"));
        Image image = imageIcon.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        backgroundLabel = new JLabel(new ImageIcon(image));
        backgroundLabel.setBounds(0, 0, 930, 768);
        add(backgroundLabel);

        // Instruction label
        labelInstruction = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        labelInstruction.setForeground(Color.WHITE);
        labelInstruction.setFont(new Font("System", Font.BOLD, 16));
        labelInstruction.setBounds(190, 150, 400, 35);
        backgroundLabel.add(labelInstruction);

        // Input field for amount
        amountTextField = new JTextField();
        amountTextField.setFont(new Font("Raleway", Font.BOLD, 22));
        amountTextField.setBounds(190, 200, 320, 25);
        backgroundLabel.add(amountTextField);

        // Deposit button
        depositButton = new JButton("DEPOSIT");
        depositButton.setBounds(350, 340, 150, 35);
        backgroundLabel.add(depositButton);

        // Back button
        backButton = new JButton("BACK");
        backButton.setBounds(350, 380, 150, 35);
        backgroundLabel.add(backButton);

        // Register action listeners
        depositButton.addActionListener(this);
        backButton.addActionListener(this);

        // Frame properties
        setLayout(null);
        setSize(900, 800);
        setUndecorated(false);
        setLocation(350, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            String amount = amountTextField.getText();
            Date date = new Date();

            if (ae.getSource() == depositButton) {
                if (amount.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit");
                } else {
                    Connn c1 = new Connn(); // Assumes Connn is your DB connection class
                    c1.s.executeUpdate("INSERT INTO bank VALUES('" + pin + "', '" + date + "', 'Deposit', '" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Deposited Successfully");
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                }
            } else if (ae.getSource() == backButton) {
                setVisible(false);
                new Transactions(pin).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Deposit("").setVisible(true);
    }
}
