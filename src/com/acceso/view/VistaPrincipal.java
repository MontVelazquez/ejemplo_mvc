package com.acceso.view;

import javax.swing.*;

public class VistaPrincipal extends JFrame {
    private final JPanel panel;
    private JLabel lblBienvenida;
    private JButton btnGestionUsuarios;
    private JButton btnReportes;

    public VistaPrincipal(String mensajeBienvenida, String rol) {
        super("Ventana Principal");

        // 1. Inicializar el panel (corregido)
        this.panel = new JPanel();
        setContentPane(this.panel);

        this.lblBienvenida = new JLabel(mensajeBienvenida);
        this.btnGestionUsuarios = new JButton("Gestión de Usuarios");
        this.btnReportes = new JButton("Ver Reportes");

        this.panel.add(this.lblBienvenida);
        this.panel.add(this.btnGestionUsuarios);
        this.panel.add(this.btnReportes);

        configurarPermisos(rol);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void configurarPermisos(String rol) {
        this.btnGestionUsuarios.setVisible(false);
        this.btnReportes.setVisible(false);

        switch (rol) {
            case "ADMIN":
                this.btnGestionUsuarios.setVisible(true);
                this.btnReportes.setVisible(true);
                break;
            case "USUARIO":
                this.btnReportes.setVisible(true);
                break;

        }
    }
}