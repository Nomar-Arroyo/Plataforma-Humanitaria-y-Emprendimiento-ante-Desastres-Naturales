package com.hospital.promifad.domain.model;

public class Proyecto {
    private final String id;
    private final String descripcion;
    private final double montoRequerido;
    private double montoActual;
    private String estado; // "PENDIENTE", "FINANCIADO"

    public Proyecto(String id, String descripcion, double montoRequerido) {
        this.id = id;
        this.descripcion = descripcion;
        this.montoRequerido = montoRequerido;
        this.montoActual = 0.0;
        this.estado = "PENDIENTE";
    }

    // AGREGA ESTO: Método para usar 'id' y quitar la advertencia
    public String getId() { 
        return id; 
    }

    public String getDescripcion() { return descripcion; }
    public double getMontoRequerido() { return montoRequerido; }
    public double getMontoActual() { return montoActual; }
    
    // AGREGA ESTO: Método para usar 'estado' y quitar la advertencia
    public String getEstado() { 
        return estado; 
    }
    
    public void aportar(double cantidad) { this.montoActual += cantidad; }
    public void setEstado(String estado) { this.estado = estado; }
}