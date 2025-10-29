package com.acceso.model;

import java.util.HashMap;
import java.util.Map;

public class Acceso {
    // Simulación de la base de datos (Usuario -> Contraseña Hash, Rol)
    private final Map<String, Usuario> usuariosBD;
    private Usuario usuarioActual; // Estado del usuario logueado

    public Acceso() {
        usuariosBD = new HashMap<>();
        // Datos de ejemplo: Usuario, Contraseña (simulada), Rol
        usuariosBD.put("admin", new Usuario("admin", "12345", "ADMIN"));
        usuariosBD.put("user1", new Usuario("user1", "pass", "USUARIO"));
        usuariosBD.put("guest", new Usuario("guest", "pass", "INVITADO"));
    }

    public Usuario autenticar(String nombreUsuario, String contrasena) {
        Usuario usuario = usuariosBD.get(nombreUsuario);

        if (usuario != null && usuario.getContrasenaHash().equals(contrasena)) {
            this.usuarioActual = usuario; // Almacena el usuario logueado
            return usuario;
        }
        this.usuarioActual = null;
        return null;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
}