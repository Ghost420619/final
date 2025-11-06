package Packages;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashMap;

public class Registration {

    private String name;
    private String address;
    private String contactNo;
    private String email;
    private String gender;
    private String password;

    // File to store user data
    private static final String USER_FILE = "users.txt";

    // Getters and setters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getContactNo() { return contactNo; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public String getPassword() { return password; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public void setEmail(String email) { this.email = email; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPassword(String password) { this.password = password; }

    // ------------------ SIGN UP ------------------
    public void SignUp() {
        JFrame frame = new JFrame("Customer Registration");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(9, 2, 10, 10));
        frame.getContentPane().setBackground(Color.BLACK);

        Font labelFont = new Font("Courier", Font.BOLD, 14);
        Font fieldFont = new Font("Courier", Font.PLAIN, 14);

        JTextField nameField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField contactField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmField = new JPasswordField();

        JTextField[] textFields = {nameField, genderField, addressField, contactField, emailField, passwordField, confirmField};
        for (JTextField tf : textFields) {
            tf.setBackground(Color.BLACK);
            tf.setForeground(Color.GREEN);
            tf.setFont(fieldFont);
        }

        JButton submitButton = new JButton("Sign Up");
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.GREEN);
        submitButton.setFont(labelFont);
        submitButton.setFocusPainted(false);

        JLabel[] labels = {
                new JLabel("Name:"), new JLabel("Gender:"), new JLabel("Address:"),
                new JLabel("Contact No:"), new JLabel("Email:"), new JLabel("Password:"),
                new JLabel("Confirm Password:")
        };
        for (JLabel lbl : labels) {
            lbl.setForeground(Color.GREEN);
            lbl.setFont(labelFont);
        }

        frame.add(labels[0]); frame.add(nameField);
        frame.add(labels[1]); frame.add(genderField);
        frame.add(labels[2]); frame.add(addressField);
        frame.add(labels[3]); frame.add(contactField);
        frame.add(labels[4]); frame.add(emailField);
        frame.add(labels[5]); frame.add(passwordField);
        frame.add(labels[6]); frame.add(confirmField);
        frame.add(new JLabel()); frame.add(submitButton);

        submitButton.addActionListener(e -> {
            String tempPass = new String(passwordField.getPassword());
            String retype = new String(confirmField.getPassword());

            if (tempPass.length() < 8) {
                JOptionPane.showMessageDialog(frame, "❌ Password must be at least 8 characters long.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!tempPass.equals(retype)) {
                JOptionPane.showMessageDialog(frame, "❌ Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            setName(nameField.getText().trim());
            setGender(genderField.getText().trim());
            setAddress(addressField.getText().trim());
            setContactNo(contactField.getText().trim());
            setEmail(emailField.getText().trim());
            setPassword(tempPass);

            // Save user to file
            saveUser();

            JOptionPane.showMessageDialog(frame,
                    "🎉 Registration completed successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            frame.dispose();
        });

        frame.setVisible(true);
    }

    // ------------------ LOGIN ------------------
    public void LogIn() {
        JFrame frame = new JFrame("Customer Log In");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 2, 10, 10));
        frame.getContentPane().setBackground(Color.BLACK);

        Font labelFont = new Font("Courier", Font.BOLD, 14);
        Font fieldFont = new Font("Courier", Font.PLAIN, 14);

        JTextField nameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JTextField[] fields = {nameField, passwordField};
        for (JTextField f : fields) {
            f.setBackground(Color.BLACK);
            f.setForeground(Color.GREEN);
            f.setFont(fieldFont);
        }

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setForeground(Color.GREEN);
        nameLabel.setFont(labelFont);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.GREEN);
        passLabel.setFont(labelFont);

        JButton loginBtn = new JButton("Log In");
        loginBtn.setBackground(Color.BLACK);
        loginBtn.setForeground(Color.GREEN);
        loginBtn.setFont(labelFont);
        loginBtn.setFocusPainted(false);

        frame.add(nameLabel); frame.add(nameField);
        frame.add(passLabel); frame.add(passwordField);
        frame.add(new JLabel()); frame.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String uname = nameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            if (checkUser(uname, pass)) {
                JOptionPane.showMessageDialog(frame, "✅ Login Successful!");
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "❌ Invalid Name or Password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setVisible(true);
    }

    // ------------------ SAVE USER ------------------
    private void saveUser() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            // Save as: name|gender|address|contact|email|password
            writer.write(name + "|" + gender + "|" + address + "|" + contactNo + "|" + email + "|" + password);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ------------------ CHECK USER ------------------
    private boolean checkUser(String uname, String pass) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(uname) && parts[5].equals(pass)) {
                    // Set current user's data
                    setName(parts[0]);
                    setGender(parts[1]);
                    setAddress(parts[2]);
                    setContactNo(parts[3]);
                    setEmail(parts[4]);
                    setPassword(parts[5]);
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ------------------ SHOW CUSTOMER DETAILS ------------------
    public void showCusDetails() {
        JTextArea details = new JTextArea(
                "Customer's Name    : " + getName() + "\n" +
                "Customer's Gender  : " + getGender() + "\n" +
                "Customer's Number  : " + getContactNo() + "\n" +
                "Customer's Email   : " + getEmail() + "\n" +
                "Customer's Address : " + getAddress()
        );
        details.setEditable(false);
        details.setBackground(Color.BLACK);
        details.setForeground(Color.GREEN);
        details.setFont(new Font("Courier", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(null, details, "Customer Details", JOptionPane.INFORMATION_MESSAGE);
    }
}
