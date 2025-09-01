package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

class BalanceEnquiry extends JFrame implements ActionListener {

    JLabel balanceLabel;
    JButton backButton;
    String pin;

    BalanceEnquiry(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");
        setLayout(null);

        // Set ATM background image
        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image atmImage = atmIcon.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(atmImage));
        background.setBounds(0, 0, 930, 768);
        add(background);

        // Label to display account balance
        balanceLabel = new JLabel();
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("System", Font.BOLD, 16));
        balanceLabel.setBounds(190, 140, 400, 35);
        background.add(balanceLabel);

        // Back button to return to transaction screen
        backButton = new JButton("BACK");
        backButton.setBounds(350, 360, 150, 35);
        backButton.addActionListener(this);
        background.add(backButton);

        // Calculate balance from transactions
        int balance = 0;
        try {
            Connn conn = new Connn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            while (rs.next()) {
                String type = rs.getString("type");
                int amount = Integer.parseInt(rs.getString("amount"));
                balance += type.equals("Deposit") ? amount : -amount;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        balanceLabel.setText("Your Current Account Balance is Rs " + balance);

        setSize(900, 800);
        setUndecorated(false);
        setLocation(350, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(pin).setVisible(true);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("").setVisible(true);
    }
}
