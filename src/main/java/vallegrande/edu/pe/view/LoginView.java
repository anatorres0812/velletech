package view;

import controller.LoginController;

import javax.swing.*;

public class LoginView extends JFrame {

    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();
    JButton btn = new JButton("Login");

    LoginController c = new LoginController();

    public LoginView() {

        setLayout(null);

        txtUser.setBounds(50, 50, 150, 25);
        txtPass.setBounds(50, 90, 150, 25);
        btn.setBounds(50, 130, 150, 30);

        add(txtUser);
        add(txtPass);
        add(btn);

        btn.addActionListener(e -> {

            if (c.login(txtUser.getText(), String.valueOf(txtPass.getPassword()))) {
                JOptionPane.showMessageDialog(this, "OK");
                new DashboardView().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error");
            }
        });

        setSize(300, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}