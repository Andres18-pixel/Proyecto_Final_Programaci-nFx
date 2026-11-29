package com.tuempresa.ezencuestafx.model;

public class Usuario {
    private final int id;
    private final String nombreCompleto;
    private final String correo;
    private final String usuario;

    public Usuario(int id, String nombreCompleto, String correo, String usuario) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.usuario = usuario;
    }

    public int getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getUsuario() { return usuario; }

    /** Primer nombre, para saludar al usuario en la interfaz. */
    public String getPrimerNombre() {
        String limpio = nombreCompleto == null ? "" : nombreCompleto.trim();
        int espacio = limpio.indexOf(' ');
        return espacio > 0 ? limpio.substring(0, espacio) : limpio;
    }
}
