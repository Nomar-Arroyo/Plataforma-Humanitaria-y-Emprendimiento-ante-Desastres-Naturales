package com.hospital.promifad.usecases.emergencia;

import com.hospital.promifad.domain.model.KitAuxilio;

public class FondoLogistico {
    private double saldoFondo;

    public FondoLogistico() {
        this.saldoFondo = 0.0;
    }

    public void recibirAporte(double monto) {
        this.saldoFondo += monto;
    }

    public boolean adquirirKit(KitAuxilio kit) {
        if (this.saldoFondo >= kit.getCostoEstimado()) {
            this.saldoFondo -= kit.getCostoEstimado();
            System.out.println("   [Rol Fondo] Kit '" + kit.getDescripcion() + "' adquirido con éxito por $" + kit.getCostoEstimado());
            return true;
        }
        System.out.println("   [Rol Fondo] Fondos insuficientes al intentar adquirir el kit por $" + kit.getCostoEstimado());
        return false;
    }

    public double getSaldoFondo() { return saldoFondo; }
}