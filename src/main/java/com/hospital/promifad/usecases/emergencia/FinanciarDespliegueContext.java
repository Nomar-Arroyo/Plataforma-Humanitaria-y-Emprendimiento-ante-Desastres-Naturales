// FinanciarDespliegueContext.java
package com.hospital.promifad.usecases.emergencia;

import com.hospital.promifad.domain.model.Persona;
import java.util.List;

public class FinanciarDespliegueContext {
    private final List<Persona> donantes;
    private final double costoEnvio;

    public FinanciarDespliegueContext(List<Persona> donantes, double costoEnvio) {
        this.donantes = donantes;
        this.costoEnvio = costoEnvio;
    }

    public void ejecutarFaseEmergencia() {
        System.out.println("=== INICIANDO CONTEXTO: EMERGENCIA LOGÍSTICA ===");
        double recaudado = 0;

        for (Persona donante : donantes) {
            DonanteActivo rolDonante = () -> {
                if (donante.cuenta().retirar(40.0)) { // Retira un aporte simulado de $40 si tiene saldo
                    System.out.println("El donante " + donante.nombre() + " aporta $40 para los Kits de Auxilio.");
                }
            };
            rolDonante.ejecutarAporte();
            recaudado += 40;

            if (recaudado >= costoEnvio) {
                System.out.println("¡Meta alcanzada! Fondos suficientes ($" + recaudado + ") para enviar la Ruta de Despliegue.\n");
                return;
            }
        }
    }
}