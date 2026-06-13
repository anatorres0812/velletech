package view;

import javax.swing.*;

public class DashboardView extends JFrame {

    public DashboardView() {

        JButton btnProductos = new JButton("Productos");

        setLayout(null);

        btnProductos.setBounds(50, 50, 200, 40);

        add(btnProductos);

        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}