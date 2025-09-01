package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Date;
import java.sql.*;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amountTextField;                // Text field to enter withdrawal amount
    JButton withdrawButton, backButton;        // Buttons for Withdraw and Back
    JLabel maxNoteLabel, instructionLabel, backgroundLabel;
    String pin;

    Withdrawl(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");

        // Set ATM background image
        ImageIcon atmImage = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaledImage = atmImage.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        backgroundLabel = new JLabel(new ImageIcon(scaledImage));
        backgroundLabel.setBounds(0, 0, 930, 768);
        add(backgroundLabel);

        // Instruction: Enter withdrawal amount
        instructionLabel = new JLabel("PLEASE ENTER YOUR AMOUNT");
        instructionLabel.setForeground(Color.WHITE);
        instructionLabel.setFont(new Font("System", Font.BOLD, 16));
        instructionLabel.setBounds(190, 140, 400, 20);
        backgroundLabel.add(instructionLabel);

        // Warning: Maximum withdrawal limit
        maxNoteLabel = new JLabel("NOTE: MAXIMUM WITHDRAWAL IS RS.15,000");
        maxNoteLabel.setForeground(Color.WHITE);
        maxNoteLabel.setFont(new Font("System", Font.BOLD, 14));
        maxNoteLabel.setBounds(190, 240, 400, 20);
        backgroundLabel.add(maxNoteLabel);

        // Text field for amount input
        amountTextField = new JTextField();
        amountTextField.setFont(new Font("Raleway", Font.BOLD, 25));
        amountTextField.setBounds(190, 190, 330, 30);
        backgroundLabel.add(amountTextField);

        // Withdraw button
        withdrawButton = new JButton("WITHDRAW");
        withdrawButton.setBounds(350, 340, 150, 35);
        backgroundLabel.add(withdrawButton);

        // Back button
        backButton = new JButton("BACK");
        backButton.setBounds(350, 380, 150, 35);
        backgroundLabel.add(backButton);

        // Action listeners
        withdrawButton.addActionListener(this);
        backButton.addActionListener(this);

        // Frame properties
        setLayout(null);
        setSize(900, 800);
        setLocation(350, 0);
        setUndecorated(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            String amount = amountTextField.getText();
            Date date = new Date();

            if (ae.getSource() == withdrawButton) {
                if (amount.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
                } else {
                    Connn c1 = new Connn(); // Your database connection class
                    ResultSet rs = c1.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");

                    int balance = 0;
                    while (rs.next()) {
                        if (rs.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(rs.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(rs.getString("amount"));
                        }
                    }

                    int withdrawAmount = Integer.parseInt(amount);

                    if (balance < withdrawAmount) {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        return;
                    }

                    if (withdrawAmount > 15000) {
                        JOptionPane.showMessageDialog(null, "Maximum withdrawal limit is Rs. 15,000");
                        return;
                    }

                    c1.s.executeUpdate("INSERT INTO bank VALUES('" + pin + "', '" + date + "', 'Withdrawl', '" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");

                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                }
            } else if (ae.getSource() == backButton) {
                setVisible(false);
                new Transactions(pin).setVisible(true);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error: " + e);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("").setVisible(true);
    }
}
