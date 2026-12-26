package guis;

import db.MYJDBC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegisterFormGUI extends Form implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    public RegisterFormGUI() {
        super("Register");
        addGuiComponents();
    }

    private void addGuiComponents() {
        // Create register label
        JLabel registerLabel = new JLabel("Register");
        registerLabel.setBounds(0, 0, 520, 100);
        registerLabel.setForeground(new Color(255, 255, 255));
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registerLabel.setFont(new Font("Dialog", Font.BOLD, 40));
        add(registerLabel);

        // Create username field
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(30, 150, 400, 25);
        usernameLabel.setForeground(new Color(255, 255, 255));
        usernameLabel.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(30, 185, 450, 55);
        usernameField.setBackground(new Color(0x123456));
        usernameField.setForeground(new Color(255, 255, 255));
        usernameField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(usernameField);

        // Create password field
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30, 280, 400, 25);
        passwordLabel.setForeground(new Color(255, 255, 255));
        passwordLabel.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(30, 315, 450, 55);
        passwordField.setBackground(new Color(0x123456));
        passwordField.setForeground(new Color(255, 255, 255));
        passwordField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(passwordField);

        // Create confirm password field
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(30, 410, 400, 25);
        confirmPasswordLabel.setForeground(new Color(255, 255, 255));
        confirmPasswordLabel.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(30, 445, 450, 55);
        confirmPasswordField.setBackground(new Color(0x123456));
        confirmPasswordField.setForeground(new Color(255, 255, 255));
        confirmPasswordField.setFont(new Font("Dialog", Font.PLAIN, 24));
        add(confirmPasswordField);

        // Create register button
        JButton registerButton = new JButton("Register");
        registerButton.setBounds(125, 550, 250, 50);
        registerButton.setFont(new Font("Dialog", Font.BOLD, 20));
        registerButton.setForeground(new Color(0x123456));
        registerButton.setBackground(new Color(255, 255, 255));
        registerButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(this);
        registerButton.setOpaque(true);
        registerButton.setBorderPainted(false);
        add(registerButton);

        // Create login label
        JLabel loginLabel = new JLabel("Already have an account? Login Here");
        loginLabel.setBounds(125, 620, 280, 30);
        loginLabel.setForeground(new Color(255, 255, 255));
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginLabel.setFont(new Font("Dialog", Font.PLAIN, 15));
        loginLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                RegisterFormGUI.this.dispose();
                new LoginFormGUI().setVisible(true);
            }
        });
        add(loginLabel);

        // Create background
        JLabel background = new JLabel();
        background.setBounds(0, 0, 520, 700);
        background.setBackground(new Color(0x123456));
        background.setOpaque(true);
        add(background);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // get username
        String username = usernameField.getText();

        // get password
        String password = new String(passwordField.getPassword());

        // get confirm password
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // validate user input
        if (validateUserInput(username, password, confirmPassword)) {
            // register user to the database
            if (MYJDBC.register(username, password)) {
                // dispose of this gui
                RegisterFormGUI.this.dispose();

                // take user back to the login gui
                LoginFormGUI loginFormGUI = new LoginFormGUI();
                loginFormGUI.setVisible(true);

                // create a result dialog
                JOptionPane.showMessageDialog(loginFormGUI,
                        "Registered Account Successfully!");
            } else {
                // register failed (likely due to the user already existing in the database)
                JOptionPane.showMessageDialog(RegisterFormGUI.this,
                        "Error: Username already taken");
            }
        } else {
            // invalid user input
            JOptionPane.showMessageDialog(RegisterFormGUI.this,
                    "Error: Username must be at least 3 characters \n" +
                            "and/or Passwords must match");
        }
    }

    private boolean validateUserInput(String username, String password, String confirmPassword) {
        // all fields must have a value
        if (username.length() == 0 || password.length() == 0 || confirmPassword.length() == 0) {
            JOptionPane.showMessageDialog(this,
                    "All fields must be filled out",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // username has to be at least 3 characters long
        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this,
                    "Username must be at least 3 characters long",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // password must be at least 6 characters long
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 6 characters long",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // password and confirm password must be the same
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                    "Passwords do not match",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // passes validation
        return true;
    }
}