package com.hospital.promifad.domain.model;

public class KitAuxilio {
    private String idKit;
    private String descripcion;
    private double costoEstimado;

    public KitAuxilio(String idKit, String descripcion, double costoEstimado) {
        this.idKit = idKit;
        this.descripcion = descripcion;
        this.costoEstimado = costoEstimado;
    }

    public String getIdKit() { return idKit; }
    public String getDescripcion() { return descripcion; }
    public double getCostoEstimado() { return costoEstimado; }
}