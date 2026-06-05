package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("Hospital Management System");

        setSize(400, 250);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Username"));

        usernameField = new JTextField();

        add(usernameField);

        add(new JLabel("Password"));

        passwordField = new JPasswordField();

        add(passwordField);

        loginButton = new JButton("Login");

        loginButton.addActionListener(this);

        add(new JLabel());

        add(loginButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = usernameField.getText();

        String password =
                String.valueOf(passwordField.getPassword());

        if(username.equals("admin")
                && password.equals("admin")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Admin Login Successful"
            );

            dispose();

            new AdminDashboard();

        }
        else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password"
            );
        }
    }
}