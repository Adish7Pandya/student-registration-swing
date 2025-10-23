
package com.example.studentreg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.Pattern;

public class StudentRegistrationApp extends JFrame {

    private JTextField nameField, ageField, emailField, phoneField;
    private JComboBox<String> genderBox;
    private JTextField courseField;
    private JTextArea addressArea;

    public StudentRegistrationApp() {
        setTitle("Student Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 500);
        setLocationRelativeTo(null);
        initUI();
        DBHelper.initDB();
    }

    private void initUI() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLbl = new JLabel("Full Name:");
        nameField = new JTextField(20);

        JLabel ageLbl = new JLabel("Age:");
        ageField = new JTextField(5);

        JLabel emailLbl = new JLabel("Email:");
        emailField = new JTextField(20);

        JLabel genderLbl = new JLabel("Gender:");
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});

        JLabel courseLbl = new JLabel("Course:");
        courseField = new JTextField(15);

        JLabel phoneLbl = new JLabel("Phone:");
        phoneField = new JTextField(12);

        JLabel addressLbl = new JLabel("Address:");
        addressArea = new JTextArea(4, 20);
        JScrollPane addressScroll = new JScrollPane(addressArea);

        JButton saveBtn = new JButton("Save");
        JButton clearBtn = new JButton("Clear");

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; panel.add(nameLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(ageLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(emailLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panel.add(genderLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 3; panel.add(genderBox, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panel.add(courseLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 4; panel.add(courseField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; panel.add(phoneLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 5; panel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 6; panel.add(addressLbl, gbc);
        gbc.gridx = 1; gbc.gridy = 6; panel.add(addressScroll, gbc);

        gbc.gridx = 0; gbc.gridy = 7; panel.add(saveBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 7; panel.add(clearBtn, gbc);

        add(panel);

        // Actions
        saveBtn.addActionListener(e -> onSave());
        clearBtn.addActionListener(e -> clearForm());
    }

    private void onSave() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String email = emailField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String course = courseField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressArea.getText().trim();

        StringBuilder errors = new StringBuilder();

        if (name.isEmpty()) errors.append("- Name is required\n");

        int age = -1;
        try {
            age = Integer.parseInt(ageText);
            if (age < 3 || age > 120) errors.append("- Age must be between 3 and 120\n");
        } catch (NumberFormatException ex) {
            errors.append("- Age must be a number\n");
        }

        if (!isValidEmail(email)) errors.append("- Email is invalid\n");
        if (course.isEmpty()) errors.append("- Course is required\n");
        if (!phone.matches("\\\\d{10}")) errors.append("- Phone must be 10 digits\n");

        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, errors.toString(), "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Student s = new Student(name, age, email, gender, course, phone, address);
        boolean ok = DBHelper.insertStudent(s);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Student saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save student. See console for details.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        String regex = \"^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$\";
        return Pattern.matches(regex, email);
    }

    private void clearForm() {
        nameField.setText(\"\");
        ageField.setText(\"\");
        emailField.setText(\"\");
        courseField.setText(\"\");
        phoneField.setText(\"\");
        addressArea.setText(\"\");
        genderBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentRegistrationApp app = new StudentRegistrationApp();
            app.setVisible(true);
        });
    }
}
