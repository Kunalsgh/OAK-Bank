package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JLabel headingLabel;
    JButton withdraw100Btn, withdraw500Btn, withdraw1000Btn, withdraw2000Btn;
    JButton withdraw5000Btn, withdraw10000Btn, backBtn;
    String pin;

    FastCash(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");

        // Load ATM background image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setBounds(0, 0, 930, 768);
        add(backgroundLabel);

        // Heading label
        headingLabel = new JLabel("SELECT WITHDRAWAL AMOUNT");
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setFont(new Font("System", Font.BOLD, 16));
        headingLabel.setBounds(230, 140, 700, 35);
        backgroundLabel.add(headingLabel);

        // Buttons for withdrawal options
        withdraw100Btn = new JButton("Rs 100");
        withdraw500Btn = new JButton("Rs 500");
        withdraw1000Btn = new JButton("Rs 1000");
        withdraw2000Btn = new JButton("Rs 2000");
        withdraw5000Btn = new JButton("Rs 5000");
        withdraw10000Btn = new JButton("Rs 10000");
        backBtn = new JButton("BACK");

        // Set button positions and add to background
        withdraw100Btn.setBounds(170, 190, 150, 35);
        withdraw500Btn.setBounds(370, 190, 150, 35);
        withdraw1000Btn.setBounds(170, 250, 150, 35);
        withdraw2000Btn.setBounds(370, 250, 150, 35);
        withdraw5000Btn.setBounds(170, 310, 150, 35);
        withdraw10000Btn.setBounds(370, 310, 150, 35);
        backBtn.setBounds(270, 380, 150, 35);

        backgroundLabel.add(withdraw100Btn);
        backgroundLabel.add(withdraw500Btn);
        backgroundLabel.add(withdraw1000Btn);
        backgroundLabel.add(withdraw2000Btn);
        backgroundLabel.add(withdraw5000Btn);
        backgroundLabel.add(withdraw10000Btn);
        backgroundLabel.add(backBtn);

        // Add action listeners
        withdraw100Btn.addActionListener(this);
        withdraw500Btn.addActionListener(this);
        withdraw1000Btn.addActionListener(this);
        withdraw2000Btn.addActionListener(this);
        withdraw5000Btn.addActionListener(this);
        withdraw10000Btn.addActionListener(this);
        backBtn.addActionListener(this);

        // Frame settings
        setLayout(null);
        setSize(930, 800);
        setLocation(350, 0);
        setUndecorated(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {
            JButton clickedButton = (JButton) ae.getSource();

            // Handle BACK button
            if (clickedButton == backBtn) {
                setVisible(false);
                new Transactions(pin).setVisible(true);
                return;
            }

            // Extract amount from button text (e.g., "Rs 100" -> 100)
            String buttonText = clickedButton.getText();
            String amountText = buttonText.replace("Rs", "").trim();
            int amount = Integer.parseInt(amountText);

            // Fetch current balance
            Connn conn = new Connn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            int balance = 0;
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            // Check for sufficient balance
            if (balance < amount) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            // Insert withdrawal transaction
            Date date = new Date();
            conn.s.executeUpdate("INSERT INTO bank VALUES('" + pin + "', '" + date + "', 'Withdrawl', '" + amount + "')");

            JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");

            // Go back to transactions screen
            setVisible(false);
            new Transactions(pin).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FastCash("").setVisible(true);
    }
}
