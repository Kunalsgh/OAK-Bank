package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame {

    JTextField cardField;
    JPasswordField pinField;

    public Login() {
        setTitle("LOGIN");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // LEFT PANEL (Branding)
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0, 102, 102));
        leftPanel.setPreferredSize(new Dimension(280, 490));
        leftPanel.setLayout(null);

        // Bank Icon
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image scaled = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel bankIconLabel = new JLabel(new ImageIcon(scaled));
        bankIconLabel.setBounds(90, 110, 100, 100);
        leftPanel.add(bankIconLabel);

        // Bank Name
        JLabel bankNameLabel = new JLabel("OAK BANK");
        bankNameLabel.setForeground(Color.WHITE);
        bankNameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bankNameLabel.setBounds(95, 220, 200, 30);
        leftPanel.add(bankNameLabel);

        // Footer
        JLabel copyright =
                new JLabel("© OAK BANK All rights reserved");
        copyright.setForeground(Color.WHITE);
        copyright.setFont(new Font("Arial", Font.PLAIN, 10));
        copyright.setBounds(70, 300, 220, 20);
        leftPanel.add(copyright);

        // RIGHT PANEL (Login form)
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setLayout(null);

        // Login Title
        JLabel loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 24));
        loginTitle.setBounds(80, 30, 200, 30);
        rightPanel.add(loginTitle);

        // CARD NO Label and Field
        JLabel cardLabel = new JLabel("CARD NO.");
        cardLabel.setBounds(80, 80, 200, 20);
        cardLabel.setFont(new Font("Arial", Font.BOLD, 15));
        rightPanel.add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(80, 100, 300, 30);
        cardField.setFont(new Font("Arial", Font.BOLD, 16));
        rightPanel.add(cardField);

        // PIN Label and Field
        JLabel pinLabel = new JLabel("PIN");
        pinLabel.setBounds(80, 140, 200, 20);
        pinLabel.setFont(new Font("Arial", Font.BOLD, 15));
        rightPanel.add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(80, 160, 300, 30);
        rightPanel.add(pinField);

        // Login Button
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0, 102, 102));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(80, 210, 100, 30);
        rightPanel.add(loginButton);

        // Sign up Option
        JLabel noAccountLabel = new JLabel("I don’t have an account");
        noAccountLabel.setBounds(80, 260, 200, 20);
        rightPanel.add(noAccountLabel);

        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setForeground(new Color(255, 0, 102));
        signUpButton.setBackground(Color.WHITE);
        signUpButton.setBorderPainted(false);
        signUpButton.setBounds(230, 255, 100, 30);
        signUpButton.setFocusPainted(false);
        signUpButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        rightPanel.add(signUpButton);

        // LOGIN BUTTON FUNCTIONALITY
        loginButton.addActionListener(e -> {
            String card = cardField.getText();
            String pin = new String(pinField.getPassword());

            try {
                Connn c = new Connn();
                String query = "SELECT * FROM login WHERE cardnumber = '" + card + "' AND pin = '" + pin + "'";
                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Incorrect Card Number or PIN");
                    cardField.setText("");
                    pinField.setText("");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // SIGNUP BUTTON FUNCTIONALITY
        signUpButton.addActionListener(e -> {
            setVisible(false);
            new Signup();
        });

        // Add Panels to Frame
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null); // Center window
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
