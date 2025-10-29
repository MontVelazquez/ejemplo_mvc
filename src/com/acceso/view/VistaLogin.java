package com.acceso.view;

import javax.swing.*;
import java.awt.event.ActionListener;

public class VistaLogin extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;
    private JLabel lblMensaje;
    private JPanel panel;

    public VistaLogin() {
        super("Sistema de Acceso");
        panel = new JPanel();
        txtUsuario = new JTextField(15);
        txtContrasena = new JPasswordField(15);
        btnLogin = new JButton("Ingresar");
        lblMensaje = new JLabel("Ingrese sus credenciales");

        panel.add(lblMensaje);
        panel.add(new JLabel("Usuario:"));
        panel.add(txtUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtContrasena);
        panel.add(btnLogin);

        this.add(panel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null); // Centrar
    }

    public void addLoginListener(ActionListener listener) {
        btnLogin.addActionListener(listener);
    }

    public String getUsuario() {
        return txtUsuario.getText();
    }

    public String getContrasena() {

        return new String(txtContrasena.getPassword());
    }

    public void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}