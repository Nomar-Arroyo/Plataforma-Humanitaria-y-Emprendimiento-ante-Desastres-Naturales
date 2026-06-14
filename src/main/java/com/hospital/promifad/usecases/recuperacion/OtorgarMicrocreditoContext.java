// OtorgarMicrocreditoContext.java
package com.hospital.promifad.usecases.recuperacion;

import com.hospital.promifad.domain.model.Persona;
import com.hospital.promifad.domain.model.Proyecto;
import java.util.List;

public class OtorgarMicrocreditoContext {
    private final EmprendedorDamnificado damnificadoRol;
    private final List<CoInversor> inversoresRoles;
    private final Proyecto proyecto;

    public OtorgarMicrocreditoContext(EmprendedorDamnificado damnificado, List<CoInversor> inversores, Proyecto proyecto) {
        this.damnificadoRol = damnificado;
        this.inversoresRoles = inversores;
        this.proyecto = proyecto;
    }

    public void ejecutarFinanciacion() {
        System.out.println("=== INICIANDO CONTEXTO: MICROCRÉDITOS PRODUCTIVOS ===");
        System.out.println("Proyecto: " + proyecto.getDescripcion() + " necesita $" + proyecto.getMontoRequerido());

        Persona emprendedor = damnificadoRol.getDatosPersona();
        double aportePorInversor = proyecto.getMontoRequerido() / inversoresRoles.size();

        for (CoInversor inversorRol : inversoresRoles) {
            Persona inversor = inversorRol.getPersona();
            if (inversor.cuenta().retirar(aportePorInversor)) {
                proyecto.aportar(aportePorInversor);
                System.out.println("Inversor " + inversor.nombre() + " co-invierte: $" + aportePorInversor);
            }
        }

        if (proyecto.getMontoActual() >= proyecto.getMontoRequerido()) {
            proyecto.setEstado("FINANCIADO");
            emprendedor.cuenta().depositar(proyecto.getMontoActual());
            damnificadoRol.recibirNotificacionExito();
            System.out.println("¡Éxito! El emprendimiento de " + emprendedor.nombre() + " está plenamente FINANCIADO.\n");
        }
    }
}