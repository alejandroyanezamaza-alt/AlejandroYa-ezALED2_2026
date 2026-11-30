package com.clubdeportivo.modelo;

// Clase que representa una reserva de la tabla reservas
public class Reserva {

    private int idReserva;
    private String cancha;
    private int idCliente;
    private String nombreCliente; // viene de la tabla clientes (join)
    private String fecha; // dd/mm/aaaa
    private String hora;  // HH:mm
    private double precio;

    public Reserva(int idReserva, String cancha, int idCliente, String nombreCliente,
                    String fecha, String hora, double precio) {
        this.idReserva = idReserva;
        this.cancha = cancha;
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.fecha = fecha;
        this.hora = hora;
        this.precio = precio;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public String getCancha() {
        return cancha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public double getPrecio() {
        return precio;
    }
}
