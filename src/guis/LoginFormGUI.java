package guis;

import constants.CommonConstants;
import db.MYJDBC;
//import quiz.app.Rules; 
import guis.SubjectSelectionGUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.prefs.Preferences;

public class LoginFormGUI extends Form implements ActionListener {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckbox;
    private static final String PREF_USERNAME = "username";
    private static final String PREF_REMEMBER = "remember";
    private JButton loginButton;

    public LoginFormGUI() {
        super("Login");
        addGuiComponents();
        loadSavedCredentials();
        setSize(520, 700);
    }

    private void loadSavedCredentials() {
        Preferences prefs = Preferences.userNodeForPackage(LoginFormGUI.class);
        boolean remember = prefs.getBoolean(PREF_REMEMBER, false);
        if (remember) {
            String savedUsername = prefs.get(PREF_USERNAME, "");
            usernameField.setText(savedUsername);
            rememberMeCheckbox.setSelected(true);
        }
    }

    private void saveCredentials(String username, boolean remember) {
        Preferences prefs = Preferences.userNodeForPackage(LoginFormGUI.class);
        if (remember) {
            prefs.put(PREF_USERNAME, username);
        } else {
            prefs.remove(PREF_USERNAME);
        }
        prefs.putBoolean(PREF_REMEMBER, remember);
    }

    private boolean validateInput(String username, String password) {
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your username",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your password",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this,
                    "Username must be at least 3 characters long",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 6 characters long",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void addGuiComponents(){
        // Create login label
        JLabel loginLabel = new JLabel("Login");
        loginLabel.setBounds(0, 0, 520, 100);
        loginLabel.setForeground(new Color(255, 255, 255));
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginLabel.setFont(new Font("Dialog", Font.BOLD, 40));
        add(loginLabel);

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

        // Create login button
        loginButton = new JButton("Login");
        loginButton.setBounds(125, 450, 250, 50);
        loginButton.setFont(new Font("Dialog", Font.BOLD, 20));
        loginButton.setForeground(new Color(0x123456));
        loginButton.setBackground(new Color(255, 255, 255));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(this);
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);
        add(loginButton);

        // Create register label
        JLabel registerLabel = new JLabel("Not a user? Register Here");
        registerLabel.setBounds(125, 520, 250, 30);
        registerLabel.setForeground(new Color(255, 255, 255));
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registerLabel.setFont(new Font("Dialog", Font.PLAIN, 15));
        registerLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                LoginFormGUI.this.dispose();
                new RegisterFormGUI().setVisible(true);
            }
        });
        add(registerLabel);

        // Create background
        JLabel background = new JLabel();
        background.setBounds(0, 0, 520, 600);
        background.setBackground(new Color(0x123456));
        background.setOpaque(true);
        add(background);

        // create remember me checkbox
        rememberMeCheckbox = new JCheckBox("Remember Me");
        rememberMeCheckbox.setBounds(30, 440, 150, 25);
        rememberMeCheckbox.setForeground(CommonConstants.TEXT_COLOR);
        rememberMeCheckbox.setBackground(CommonConstants.BACKGROUND_COLOR);
        add(rememberMeCheckbox);

        // create forgot password label
        JLabel forgotPasswordLabel = new JLabel("Forgot Password?");
        forgotPasswordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        forgotPasswordLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordLabel.setForeground(CommonConstants.TEXT_COLOR);

        forgotPasswordLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // TODO: Implement password reset functionality
                JOptionPane.showMessageDialog(LoginFormGUI.this,
                        "Password reset functionality coming soon!",
                        "Feature Not Available",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
        forgotPasswordLabel.setBounds(125, 620, 250, 30);
        add(forgotPasswordLabel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            // get username and password
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            // validate input
            if (!validateInput(username, password)) {
                return;
            }

            // save credentials if remember me is checked
            saveCredentials(username, rememberMeCheckbox.isSelected());

            // check database if the username and password combo is valid
            if (MYJDBC.validateLogin(username, password)) {
                // login successful
                JOptionPane.showMessageDialog(LoginFormGUI.this,
                        "Login Successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                setVisible(false);
                // new Rules(username);
                new SubjectSelectionGUI(username).setVisible(true);
            } else {
                // login failed
                JOptionPane.showMessageDialog(LoginFormGUI.this,
                        "Invalid username or password",
                        "Login Error",
                        JOptionPane.ERROR_MESSAGE);
                // Clear password field for security
                passwordField.setText("");
            }
        }
    }
}

















