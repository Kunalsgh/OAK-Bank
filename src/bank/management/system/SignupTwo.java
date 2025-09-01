package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class SignupTwo extends JFrame implements ActionListener {

    // Labels
    JLabel labelHeading, labelReligion, labelCategory, labelIncome, labelEducation, labelOccupation;
    JLabel labelPan, labelAadhar, labelSeniorCitizen, labelExistingAccount, labelQualification;
    JLabel labelFormText, labelFormNo;

    // Buttons
    JButton nextButton, backButton;

    // Radio Buttons
    JRadioButton radioSeniorYes, radioSeniorNo, radioExistYes, radioExistNo;

    // Text Fields
    JTextField panField, aadharField;

    // Combo Boxes
    JComboBox<String> religionBox, categoryBox, incomeBox, educationBox, occupationBox;

    String formno;

    SignupTwo(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        // Bank icon
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icons/bank.png"));
        Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon resizedIcon = new ImageIcon(img);
        JLabel bankIcon = new JLabel(resizedIcon);
        bankIcon.setBounds(20, 10, 100, 100);
        add(bankIcon);

        // Form number display
        labelFormText = new JLabel("Form No:");
        labelFormNo = new JLabel(formno);
        labelFormText.setFont(new Font("Raleway", Font.BOLD, 13));
        labelFormNo.setFont(new Font("Raleway", Font.BOLD, 13));
        labelFormText.setBounds(590, 30, 80, 20);
        labelFormNo.setBounds(650, 30, 100, 20);
        add(labelFormText);
        add(labelFormNo);

        // Heading
        labelHeading = new JLabel("Additional Details");
        labelHeading.setFont(new Font("Raleway", Font.BOLD, 22));
        labelHeading.setBounds(280, 30, 400, 40);
        add(labelHeading);

        // Form Labels
        labelReligion = new JLabel("Religion:");
        labelCategory = new JLabel("Category:");
        labelIncome = new JLabel("Income:");
        labelEducation = new JLabel("Educational");
        labelQualification = new JLabel("Qualification:");
        labelOccupation = new JLabel("Occupation:");
        labelPan = new JLabel("PAN Number:");
        labelAadhar = new JLabel("Aadhar Number:");
        labelSeniorCitizen = new JLabel("Senior Citizen:");
        labelExistingAccount = new JLabel("Existing Account:");

        JLabel[] labels = {
            labelReligion, labelCategory, labelIncome, labelEducation,
            labelOccupation, labelPan, labelAadhar, labelSeniorCitizen,
            labelExistingAccount, labelQualification
        };

        for (JLabel label : labels) {
            label.setFont(new Font("Raleway", Font.BOLD, 18));
        }

        // ComboBox Initialization
        religionBox = new JComboBox<>(new String[]{"Hindu", "Muslim", "Sikh", "Christian", "Other"});
        categoryBox = new JComboBox<>(new String[]{"General", "OBC", "SC", "ST", "Other"});
        incomeBox = new JComboBox<>(new String[]{"Null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000", "Above 10,00,000"});
        educationBox = new JComboBox<>(new String[]{"Non-Graduate", "Graduate", "Post-Graduate", "Doctrate", "Others"});
        occupationBox = new JComboBox<>(new String[]{"Salaried", "Self-Employmed", "Business", "Student", "Retired", "Others"});

        JComboBox[] boxes = {religionBox, categoryBox, incomeBox, educationBox, occupationBox};
        for (JComboBox box : boxes) {
            box.setFont(new Font("Raleway", Font.BOLD, 14));
            box.setBackground(Color.WHITE);
        }

        // Text Fields
        panField = new JTextField();
        aadharField = new JTextField();
        panField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharField.setFont(new Font("Raleway", Font.BOLD, 14));

        // Radio Buttons
        radioSeniorYes = new JRadioButton("Yes");
        radioSeniorNo = new JRadioButton("No");
        radioExistYes = new JRadioButton("Yes");
        radioExistNo = new JRadioButton("No");

        for (JRadioButton rb : new JRadioButton[]{radioSeniorYes, radioSeniorNo, radioExistYes, radioExistNo}) {
            rb.setFont(new Font("Raleway", Font.BOLD, 14));
            rb.setBackground(Color.WHITE);
        }

        // Grouping Radio Buttons
        ButtonGroup groupSenior = new ButtonGroup();
        groupSenior.add(radioSeniorYes);
        groupSenior.add(radioSeniorNo);

        ButtonGroup groupExist = new ButtonGroup();
        groupExist.add(radioExistYes);
        groupExist.add(radioExistNo);

        // Buttons
        nextButton = new JButton("Next");
        backButton = new JButton("Back");

        for (JButton btn : new JButton[]{nextButton, backButton}) {
            btn.setFont(new Font("Raleway", Font.BOLD, 14));
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.WHITE);
        }

        // Set Layout to Null
        setLayout(null);

        // Adding Components
        labelReligion.setBounds(100, 120, 100, 30);
        religionBox.setBounds(350, 120, 320, 30);
        add(labelReligion); add(religionBox);

        labelCategory.setBounds(100, 170, 100, 30);
        categoryBox.setBounds(350, 170, 320, 30);
        add(labelCategory); add(categoryBox);

        labelIncome.setBounds(100, 220, 100, 30);
        incomeBox.setBounds(350, 220, 320, 30);
        add(labelIncome); add(incomeBox);

        labelEducation.setBounds(100, 270, 150, 30);
        educationBox.setBounds(350, 270, 320, 30);
        add(labelEducation); add(educationBox);

        labelQualification.setBounds(100, 290, 150, 30);
        add(labelQualification);

        labelOccupation.setBounds(100, 340, 150, 30);
        occupationBox.setBounds(350, 340, 320, 30);
        add(labelOccupation); add(occupationBox);

        labelPan.setBounds(100, 390, 150, 30);
        panField.setBounds(350, 390, 320, 30);
        add(labelPan); add(panField);

        labelAadhar.setBounds(100, 440, 180, 30);
        aadharField.setBounds(350, 440, 320, 30);
        add(labelAadhar); add(aadharField);

        labelSeniorCitizen.setBounds(100, 490, 150, 30);
        radioSeniorYes.setBounds(350, 490, 100, 30);
        radioSeniorNo.setBounds(460, 490, 100, 30);
        add(labelSeniorCitizen); add(radioSeniorYes); add(radioSeniorNo);

        labelExistingAccount.setBounds(100, 540, 180, 30);
        radioExistYes.setBounds(350, 540, 100, 30);
        radioExistNo.setBounds(460, 540, 100, 30);
        add(labelExistingAccount); add(radioExistYes); add(radioExistNo);

        nextButton.setBounds(570, 640, 100, 30);
        backButton.setBounds(450, 640, 100, 30);
        add(nextButton); add(backButton);

        // Add action listeners
        nextButton.addActionListener(this);
        backButton.addActionListener(this);

        // Frame settings
        getContentPane().setBackground(Color.WHITE);
        setSize(750, 750);
        setLocation(400, 60);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backButton) {
            new Signup().setVisible(true);
            setVisible(false);
            return;
        }

        // Fetch values
        String religion = (String) religionBox.getSelectedItem(); 
        String category = (String) categoryBox.getSelectedItem();
        String income = (String) incomeBox.getSelectedItem();
        String education = (String) educationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();
        String pan = panField.getText();
        String aadhar = aadharField.getText();
        String seniorCitizen = radioSeniorYes.isSelected() ? "Yes" : radioSeniorNo.isSelected() ? "No" : "";
        String existingAccount = radioExistYes.isSelected() ? "Yes" : radioExistNo.isSelected() ? "No" : "";

        try {
            if (aadhar.equals("")) {
                JOptionPane.showMessageDialog(null, "Aadhar Number is required.");
            } else {
                Connn c = new Connn();
                String query = "INSERT INTO signuptwo VALUES ('" + formno + "','" + religion + "','" + category + "','" +
                        income + "','" + education + "','" + occupation + "','" + pan + "','" + aadhar + "','" +
                        seniorCitizen + "','" + existingAccount + "')";
                c.s.executeUpdate(query);
                new SignupThree(formno).setVisible(true);
                setVisible(false);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignupTwo("").setVisible(true);
    }
}
