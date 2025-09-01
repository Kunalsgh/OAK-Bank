package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    JButton exitButton;
    JLabel statementLabel, bankTitleLabel, accountLabel, balanceLabel;

    MiniStatement(String pin) {
        setTitle("OAK BANK STATEMENT");
        getContentPane().setBackground(Color.WHITE);
        setSize(400, 600);
        setLocationRelativeTo(null); // Center the window
        setLayout(null);

        // Label to display the bank name
        bankTitleLabel = new JLabel("OAK BANK");
        bankTitleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        bankTitleLabel.setBounds(151, 80, 100, 20);
        add(bankTitleLabel);

        // Bank logo
        ImageIcon logoIcon = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image logoImage = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(logoImage);
        JLabel logoLabel = new JLabel(scaledIcon);
        logoLabel.setBounds(160, 15, 60, 60);
        add(logoLabel);

        // Label to show masked account/card number
        accountLabel = new JLabel();
        accountLabel.setBounds(20, 120, 350, 20);
        add(accountLabel);

        // Label to display mini statement (transaction history)
        statementLabel = new JLabel();
        statementLabel.setBounds(30, 140, 400, 200);
        add(statementLabel);

        // Label to show total balance
        balanceLabel = new JLabel();
        balanceLabel.setBounds(30, 400, 300, 20);
        add(balanceLabel);

        // Exit button
        exitButton = new JButton("Exit");
        exitButton.setBounds(250, 500, 100, 25);
        exitButton.setBackground(Color.BLACK);
        exitButton.setForeground(Color.WHITE);
        exitButton.addActionListener(this);
        add(exitButton);

        try {
            // Fetch and mask card number from login using pin
            Connn conn = new Connn();
            ResultSet rs = conn.s.executeQuery("SELECT cardnumber FROM login WHERE pin = '" + pin + "'");
            if (rs.next()) {
                String cardno = rs.getString("cardnumber");
                String maskedCard = "XXXXXXX" + cardno.substring(cardno.length() - 4);
                accountLabel.setText("Account Number: " + maskedCard);
            } else {
                accountLabel.setText("Account not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            // Fetch transaction history and calculate balance
            int balance = 0;
            Connn conn = new Connn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            StringBuilder statementHtml = new StringBuilder("<html>");
            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                statementHtml.append(date).append("&nbsp;&nbsp;&nbsp;&nbsp;")
                             .append(type).append("&nbsp;&nbsp;&nbsp;&nbsp;")
                             .append(amount).append("<br><br>");

                if (type.equals("Deposit")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }
            statementHtml.append("</html>");
            statementLabel.setText(statementHtml.toString());
            balanceLabel.setText("Your total Balance is Rs " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        setVisible(false); // Close the mini statement window
    }

    public static void main(String[] args) {
        new MiniStatement("1234").setVisible(true); // Replace with a valid PIN for real use
    }
}
