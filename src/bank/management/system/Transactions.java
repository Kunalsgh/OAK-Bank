package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Transactions extends JFrame implements ActionListener {

    JLabel labelInstruction;
    JButton btnDeposit, btnWithdraw, btnFastCash, btnMiniStatement, btnPinChange, btnBalanceEnquiry, btnExit;
    String pin;

    Transactions(String pin) {
        this.pin = pin;
        setTitle("OAK BANK ATM");

        // Set ATM background image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icons/atm3.jpg"));
        Image backgroundImg = backgroundIcon.getImage().getScaledInstance(930, 768, Image.SCALE_DEFAULT);
        JLabel background = new JLabel(new ImageIcon(backgroundImg));
        background.setBounds(0, 0, 930, 768);
        add(background);

        setLayout(null);

        // Instruction Label
        labelInstruction = new JLabel("Please Select Your Transaction");
        labelInstruction.setForeground(Color.WHITE);
        labelInstruction.setFont(new Font("System", Font.BOLD, 16));
        labelInstruction.setBounds(230, 130, 400, 30);
        background.add(labelInstruction);

        Font buttonFont = new Font("System", Font.BOLD, 13);

        // Transaction Buttons
        btnDeposit = new JButton("DEPOSIT");
        btnDeposit.setBounds(180, 190, 160, 30);
        btnDeposit.setFont(buttonFont);
        background.add(btnDeposit);

        btnWithdraw = new JButton("CASH WITHDRAW");
        btnWithdraw.setBounds(360, 190, 160, 30);
        btnWithdraw.setFont(buttonFont);
        background.add(btnWithdraw);

        btnFastCash = new JButton("FAST CASH");
        btnFastCash.setBounds(180, 250, 160, 30);
        btnFastCash.setFont(buttonFont);
        background.add(btnFastCash);

        btnMiniStatement = new JButton("MINI STATEMENT");
        btnMiniStatement.setBounds(360, 250, 160, 30);
        btnMiniStatement.setFont(buttonFont);
        background.add(btnMiniStatement);

        btnPinChange = new JButton("PIN CHANGE");
        btnPinChange.setBounds(180, 310, 160, 30);
        btnPinChange.setFont(buttonFont);
        background.add(btnPinChange);

        btnBalanceEnquiry = new JButton("BALANCE ENQUIRY");
        btnBalanceEnquiry.setBounds(360, 310, 160, 30);
        btnBalanceEnquiry.setFont(buttonFont);
        background.add(btnBalanceEnquiry);

        btnExit = new JButton("EXIT");
        btnExit.setBounds(250, 375, 180, 30);
        btnExit.setFont(buttonFont);
        background.add(btnExit);

        // Add Action Listeners
        btnDeposit.addActionListener(this);
        btnWithdraw.addActionListener(this);
        btnFastCash.addActionListener(this);
        btnMiniStatement.addActionListener(this);
        btnPinChange.addActionListener(this);
        btnBalanceEnquiry.addActionListener(this);
        btnExit.addActionListener(this);

        // Frame Configuration
        setSize(900, 800);
        setLocation(350, 0);
        setUndecorated(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == btnDeposit) {
            setVisible(false);
            new Deposit(pin).setVisible(true);
        } else if (ae.getSource() == btnWithdraw) {
            setVisible(false);
            new Withdrawl(pin).setVisible(true);
        } else if (ae.getSource() == btnFastCash) {
            setVisible(false);
            new FastCash(pin).setVisible(true);
        } else if (ae.getSource() == btnMiniStatement) {
            new MiniStatement(pin).setVisible(true);
        } else if (ae.getSource() == btnPinChange) {
            setVisible(false);
            new Pin(pin).setVisible(true);
        } else if (ae.getSource() == btnBalanceEnquiry) {
            setVisible(false);
            new BalanceEnquiry(pin).setVisible(true);
        } else if (ae.getSource() == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Transactions("").setVisible(true);
    }
}
