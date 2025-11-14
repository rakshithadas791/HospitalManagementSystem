package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;

    public LoginForm() {
        setTitle("Hospital Management Login");
        setSize(420, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Username:");
        gbc.gridx = 0; gbc.gridy = 0; add(lblUser, gbc);

        txtUser = new JTextField();
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0; add(txtUser, gbc);

        JLabel lblPass = new JLabel("Password:");
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; add(lblPass, gbc);

        txtPass = new JPasswordField();
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0; add(txtPass, gbc);

        JButton btnLogin = new JButton("Login");
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; add(btnLogin, gbc);

        JButton btnExit = new JButton("Exit");
        gbc.gridx = 1; gbc.gridy = 2; add(btnExit, gbc);

        btnLogin.addActionListener(e -> doLogin());
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void doLogin() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword()).trim();

        // Simple hardcoded credential check for demo
        if (user.equals("admin") && pass.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            dispose();
            new MainDashboard();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials! (Use admin / admin123)");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginForm::new);
    }
}
