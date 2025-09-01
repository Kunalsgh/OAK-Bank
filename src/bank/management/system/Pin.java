package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Pin extends JFrame implements ActionListener {

    JPasswordField newPinField, reEnterPinField;
    JButton changePinButton, backButton;
    JLabel titleLabel, newPinLabel, reEnterPinLabel;
    String pin;

    Pin(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");
        setLayout(null);

        // Background ATM image
        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image atmImage = atmIcon.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(atmImage));
        background.setBounds(0, 0, 930, 768);
        add(background);

        // Title Label - "CHANGE YOUR PIN"
        titleLabel = new JLabel("CHANGE YOUR PIN");
        titleLabel.setFont(new Font("System", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(270, 130, 800, 35);
        background.add(titleLabel);

        // Label - "New PIN"
        newPinLabel = new JLabel("New PIN:");
        newPinLabel.setFont(new Font("System", Font.BOLD, 16));
        newPinLabel.setForeground(Color.WHITE);
        newPinLabel.setBounds(180, 197, 150, 35);
        background.add(newPinLabel);

        // Label - "Re-Enter New PIN"
        reEnterPinLabel = new JLabel("Re-Enter New PIN:");
        reEnterPinLabel.setFont(new Font("System", Font.BOLD, 16));
        reEnterPinLabel.setForeground(Color.WHITE);
        reEnterPinLabel.setBounds(180, 247, 200, 35);
        background.add(reEnterPinLabel);

        // New PIN input field
        newPinField = new JPasswordField();
        newPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        newPinField.setBounds(350, 200, 180, 25);
        background.add(newPinField);

        // Re-enter PIN input field
        reEnterPinField = new JPasswordField();
        reEnterPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        reEnterPinField.setBounds(350, 250, 180, 25);
        background.add(reEnterPinField);

        // Change PIN button
        changePinButton = new JButton("CHANGE");
        changePinButton.setBounds(350, 340, 150, 35);
        changePinButton.addActionListener(this);
        background.add(changePinButton);

        // Back button
        backButton = new JButton("BACK");
        backButton.setBounds(350, 380, 150, 35);
        backButton.addActionListener(this);
        background.add(backButton);

        setSize(900, 800);
        setLocation(350, 0);
        setUndecorated(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            String newPin = newPinField.getText();
            String rePin = reEnterPinField.getText();

            // Validation
            if (!newPin.equals(rePin)) {
                JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                return;
            }

            if (newPin.isEmpty() || rePin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "PIN fields cannot be empty");
                return;
            }

            if (ae.getSource() == changePinButton) {
                Connn conn = new Connn();

                // Update PIN in all relevant tables
                String q1 = "UPDATE bank SET pin = '" + rePin + "' WHERE pin = '" + pin + "'";
                String q2 = "UPDATE login SET pin = '" + rePin + "' WHERE pin = '" + pin + "'";
                String q3 = "UPDATE signupthree SET pin = '" + rePin + "' WHERE pin = '" + pin + "'";

                conn.s.executeUpdate(q1);
                conn.s.executeUpdate(q2);
                conn.s.executeUpdate(q3);

                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new Transactions(rePin).setVisible(true);

            } else if (ae.getSource() == backButton) {
                new Transactions(pin).setVisible(true);
                setVisible(false);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Pin("").setVisible(true);
    }
}
