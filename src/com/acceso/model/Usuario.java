package com.acceso.model;

public class Usuario {
    private String nombreUsuario;
    private String contrasenaHash;
    private String rol;

    public Usuario(String nombreUsuario, String contrasenaHash, String rol) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
        this.rol = rol;
    }

    // Getters y Setters
    public String getNombreUsuario() { return nombreUsuario; }
    public String getRol() { return rol; }
    public String getContrasenaHash(){
        return contrasenaHash;
    }
    // ... otros getters
}
