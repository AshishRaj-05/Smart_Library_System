package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.UserDAO;
import library.model.User;
import library.service.Session;

public class LoginGUI extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;

    public LoginGUI() {
        setTitle("Smart Library System - Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginButton = new JButton("Login");
        add(new JLabel(""));
        add(loginButton);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(username, password);

        if (user != null) {

            Session.userId = user.getUserId();
            Session.name = user.getName();
            Session.role = user.getRole();

            JOptionPane.showMessageDialog(this, "Login Successful: " + user.getRole());

            if (user.getRole().equalsIgnoreCase("admin")) {
                new AdminDashboardGUI();
            } else {
                new StudentDashboardGUI();
            }

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password");
        }
    }
}