package com.acceso.controller;

import com.acceso.model.Acceso;
import com.acceso.model.Usuario;
import com.acceso.view.VistaLogin;
import com.acceso.view.VistaPrincipal; // Asumimos que existe esta Vista

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorAcceso {
    private final Acceso modelo;
    private final VistaLogin vistaLogin;

    public ControladorAcceso(Acceso modelo, VistaLogin vistaLogin) {
        this.modelo = modelo;
        this.vistaLogin = vistaLogin;

        this.vistaLogin.addLoginListener(new LoginListener());
    }

    public void iniciarAplicacion() {
        vistaLogin.setVisible(true);
    }

    /**
     * Clase interna que implementa la lógica de respuesta al clic del botón.
     */
    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String usuario = vistaLogin.getUsuario();
            String contrasena = vistaLogin.getContrasena();

            Usuario usuarioLogueado = modelo.autenticar(usuario, contrasena);

            if (usuarioLogueado != null) {
                vistaLogin.mostrarMensaje("¡Acceso exitoso!");
                vistaLogin.setVisible(false);

                // Redireccionar o mostrar la siguiente vista según el rol
                abrirVistaPrincipal(usuarioLogueado);
            } else {
                vistaLogin.mostrarMensaje("Error: Credenciales inválidas.");
            }
        }
    }

    /**
     * Lógica de gestión de roles (Controlador).
     */
    private void abrirVistaPrincipal(Usuario usuario) {
        String mensajeBienvenida;
        String rol = usuario.getRol();

        if (rol.equals("ADMIN")) {
            mensajeBienvenida = "Bienvenido, Administrador. Tienes acceso total.";
        } else if (rol.equals("USUARIO")) {
            mensajeBienvenida = "Bienvenido, Usuario estándar. Acceso limitado.";
        } else {
            mensajeBienvenida = "Bienvenido, " + rol + ".";
        }

        // Abrir la vista principal y pasar el mensaje de bienvenida y el rol
        VistaPrincipal vistaPrincipal = new VistaPrincipal(mensajeBienvenida, rol);
        vistaPrincipal.setVisible(true);
    }
}
