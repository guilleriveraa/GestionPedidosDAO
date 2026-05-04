package com.gestor.model;

import java.time.LocalDate;

public class Pedido {
    private int id;
    private String descripcion;
    private int cantidad;
    private LocalDate fecha;
    private int clienteId;

    // Constructor vacío
    public Pedido() {}

    // Constructor sin ID
    public Pedido(String descripcion, int cantidad, LocalDate fecha, int clienteId) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.clienteId = clienteId;
    }

    // Constructor con ID
    public Pedido(int id, String descripcion, int cantidad, LocalDate fecha, int clienteId) {
        this.id = id;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.clienteId = clienteId;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    @Override
    public String toString() {
        return id + " - " + descripcion + " | Cantidad: " + cantidad + 
               " | Fecha: " + fecha + " | Cliente ID: " + clienteId;
    }
}