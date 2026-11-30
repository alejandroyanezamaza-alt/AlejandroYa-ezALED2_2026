package com.clubdeportivo.modelo;

// Clase que representa un cliente de la tabla clientes
public class Cliente {

    private int idCliente;
    private String nombre;
    private String telefono;
    private boolean socio;

    public Cliente(int idCliente, String nombre, String telefono, boolean socio) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.socio = socio;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean isSocio() {
        return socio;
    }
}
