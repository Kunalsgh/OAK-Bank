package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {

    JLabel labelTitle, labelAccountType, labelCard, labelCardNumber, labelCardNote, labelPin, labelPinNumber,
            labelPinNote, labelServices, labelFormNo, labelFormValue;

    JRadioButton savingAcc, fixedDepositAcc, currentAcc;
    JCheckBox atmCard, internetBanking, mobileBanking, emailAlerts, chequeBook, eStatement, declaration;
    JButton submit, cancel;

    String formno;

    SignupThree(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");

        setLayout(null);

        // Bank icon
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon scaledIcon = new ImageIcon(image);
        JLabel logo = new JLabel(scaledIcon);
        logo.setBounds(20, 10, 100, 100);
        add(logo);

        // Form No.
        labelFormNo = new JLabel("Form No:");
        labelFormNo.setFont(new Font("Raleway", Font.BOLD, 14));
        labelFormNo.setBounds(580, 30, 80, 20);
        add(labelFormNo);

        labelFormValue = new JLabel(formno);
        labelFormValue.setFont(new Font("Raleway", Font.BOLD, 14));
        labelFormValue.setBounds(650, 30, 100, 20);
        add(labelFormValue);

        // Title
        labelTitle = new JLabel("Account Details");
        labelTitle.setFont(new Font("Raleway", Font.BOLD, 26));
        labelTitle.setBounds(280, 40, 400, 40);
        add(labelTitle);

        // Account Type
        labelAccountType = new JLabel("Account Type:");
        labelAccountType.setFont(new Font("Raleway", Font.BOLD, 18));
        labelAccountType.setBounds(100, 130, 200, 30);
        add(labelAccountType);

        savingAcc = new JRadioButton("Saving Account");
        fixedDepositAcc = new JRadioButton("Fixed Deposit Account");
        currentAcc = new JRadioButton("Current Account");

        savingAcc.setFont(new Font("Raleway", Font.BOLD, 16));
        fixedDepositAcc.setFont(new Font("Raleway", Font.BOLD, 16));
        currentAcc.setFont(new Font("Raleway", Font.BOLD, 16));

        savingAcc.setBackground(Color.WHITE);
        fixedDepositAcc.setBackground(Color.WHITE);
        currentAcc.setBackground(Color.WHITE);

        ButtonGroup accountTypeGroup = new ButtonGroup();
        accountTypeGroup.add(savingAcc);
        accountTypeGroup.add(fixedDepositAcc);
        accountTypeGroup.add(currentAcc);

        savingAcc.setBounds(120, 170, 180, 30);
        fixedDepositAcc.setBounds(310, 170, 220, 30);
        currentAcc.setBounds(540, 170, 200, 30);

        add(savingAcc);
        add(fixedDepositAcc);
        add(currentAcc);

        // Card Number
        labelCard = new JLabel("Card Number:");
        labelCard.setFont(new Font("Raleway", Font.BOLD, 18));
        labelCard.setBounds(100, 220, 200, 30);
        add(labelCard);

        labelCardNumber = new JLabel("XXXX-XXXX-XXXX-4184");
        labelCardNumber.setFont(new Font("Raleway", Font.BOLD, 18));
        labelCardNumber.setBounds(330, 220, 300, 30);
        add(labelCardNumber);

        labelCardNote = new JLabel("(Your 16-digit Card number)");
        labelCardNote.setFont(new Font("Raleway", Font.PLAIN, 12));
        labelCardNote.setBounds(100, 250, 200, 20);
        add(labelCardNote);

        JLabel labelCardNote2 = new JLabel("It would appear on ATM Card/Cheque Book and Statements");
        labelCardNote2.setFont(new Font("Raleway", Font.PLAIN, 12));
        labelCardNote2.setBounds(330, 250, 400, 20);
        add(labelCardNote2);

        // PIN
        labelPin = new JLabel("PIN:");
        labelPin.setFont(new Font("Raleway", Font.BOLD, 18));
        labelPin.setBounds(100, 290, 200, 30);
        add(labelPin);

        labelPinNumber = new JLabel("XXXX");
        labelPinNumber.setFont(new Font("Raleway", Font.BOLD, 18));
        labelPinNumber.setBounds(330, 290, 200, 30);
        add(labelPinNumber);

        labelPinNote = new JLabel("(4-digit password)");
        labelPinNote.setFont(new Font("Raleway", Font.PLAIN, 12));
        labelPinNote.setBounds(100, 320, 200, 20);
        add(labelPinNote);

        // Services
        labelServices = new JLabel("Services Required:");
        labelServices.setFont(new Font("Raleway", Font.BOLD, 18));
        labelServices.setBounds(100, 360, 200, 30);
        add(labelServices);

        atmCard = new JCheckBox("ATM CARD");
        internetBanking = new JCheckBox("Internet Banking");
        mobileBanking = new JCheckBox("Mobile Banking");
        emailAlerts = new JCheckBox("EMAIL Alerts");
        chequeBook = new JCheckBox("Cheque Book");
        eStatement = new JCheckBox("E-Statement");
        declaration = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge.", true);

        JCheckBox[] checks = {atmCard, internetBanking, mobileBanking, emailAlerts, chequeBook, eStatement};
        int y = 400;
        for (int i = 0; i < checks.length; i++) {
            checks[i].setFont(new Font("Raleway", Font.BOLD, 16));
            checks[i].setBackground(Color.WHITE);
            checks[i].setBounds(100 + (i % 2) * 250, y, 200, 30);
            add(checks[i]);
            if (i % 2 != 0) y += 40;
        }

        declaration.setFont(new Font("Raleway", Font.BOLD, 12));
        declaration.setBackground(Color.WHITE);
        declaration.setBounds(100, 560, 700, 20);
        add(declaration);

        // Buttons
        submit = new JButton("Submit");
        cancel = new JButton("Cancel");

        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBackground(Color.BLACK);
        cancel.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        cancel.setForeground(Color.WHITE);

        submit.setBounds(250, 600, 100, 30);
        cancel.setBounds(420, 600, 100, 30);

        add(submit);
        add(cancel);

        submit.addActionListener(this);
        cancel.addActionListener(this);

        getContentPane().setBackground(Color.WHITE);
        setSize(750, 700);
        setLocation(400, 100);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
            return;
        }

        String accountType = null;
        if (savingAcc.isSelected()) accountType = "Saving Account";
        else if (fixedDepositAcc.isSelected()) accountType = "Fixed Deposit Account";
        else if (currentAcc.isSelected()) accountType = "Current Account";

        Random ran = new Random();
        String cardnumber = "" + Math.abs((ran.nextLong() % 90000000L) + 5040936000000000L);
        String pin = "" + Math.abs((ran.nextLong() % 9000L) + 1000L);

        StringBuilder facility = new StringBuilder();
        if (atmCard.isSelected()) facility.append(" ATM Card");
        if (internetBanking.isSelected()) facility.append(" Internet Banking");
        if (mobileBanking.isSelected()) facility.append(" Mobile Banking");
        if (emailAlerts.isSelected()) facility.append(" EMAIL Alerts");
        if (chequeBook.isSelected()) facility.append(" Cheque Book");
        if (eStatement.isSelected()) facility.append(" E-Statement");

        try {
            if (accountType == null) {
                JOptionPane.showMessageDialog(null, "Please select an account type");
            } else {
                Connn c1 = new Connn();
                String q1 = "insert into signupthree values('" + formno + "','" + accountType + "','" + cardnumber + "','" + pin + "','" + facility + "')";
                String q2 = "insert into login(cardnumber, pin) values('" + cardnumber + "','" + pin + "')";

                c1.s.executeUpdate(q1);
                c1.s.executeUpdate(q2);

                JOptionPane.showMessageDialog(null, "Card Number: " + cardnumber + "\nPIN: " + pin);
                new Deposit(pin).setVisible(true);
                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignupThree("").setVisible(true);
    }
}
