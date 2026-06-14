package com.hospital.infrastructure;

// CORRECCIÓN DE IMPORTS: Añadido 'promifad' según tu árbol de archivos
import com.hospital.promifad.domain.model.*;
import com.hospital.promifad.usecases.emergencia.*;
import com.hospital.promifad.usecases.recuperacion.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================================");
        System.out.println("     SISTEMA DE RESILIENCIA Y FINANCIACIÓN HUMANITARIA   ");
        System.out.println("========================================================");

        // 1. INICIALIZACIÓN DE DATOS (Capa de Dominio - Anémica / DDD)
        // Se asume saldo inicial en las cuentas para poder operar
        CuentaSolidaria cuentaJuan = new CuentaSolidaria(100.0);
        CuentaSolidaria cuentaMaria = new CuentaSolidaria(250.0);
        CuentaSolidaria cuentaCarlos = new CuentaSolidaria(40.0);

        Persona juan = new Persona("PER-01", "Juan Pérez", "Ninguna", cuentaJuan);
        Persona maria = new Persona("PER-02", "María López", "Zonificación de Riesgo", cuentaMaria);
        Persona carlos = new Persona("PER-03", "Carlos Mendoza", "Ninguna", cuentaCarlos);

        // 2. EJECUCIÓN FASE DE EMERGENCIA (Fase 2 - DCI)
        System.out.println("\n>>> [INICIANDO FASE 1: DESPLIEGUE DE EMERGENCIA] <<<");
        List<Persona> grupoDonantes = List.of(juan, maria, carlos);
        
        // Costo de envío de Kits simulado
        FinanciarDespliegueContext contextoEmergencia = new FinanciarDespliegueContext(grupoDonantes, 120.0);
        contextoEmergencia.ejecutarFaseEmergencia();


        // 3. CAMBIO DE ESCENARIO: FASE DE RECUPERACIÓN (Fase 3 - DCI)
        System.out.println("\n>>> [INICIANDO FASE 2: REACTIVACIÓN ECONÓMICA] <<<");
        
        // El mismo objeto 'juan' ahora requiere un microcrédito para su barbería
        Proyecto barberiaResiliente = new Proyecto("PROY-01", "Reconstrucción Barbería El Estilo", 300.0);

        // Mapeo dinámico de Roles bajo demanda (DCI)
        EmprendedorDamnificado emprendedorRol = new EmprendedorDamnificado() {
            @Override
            public Persona getDatosPersona() { return juan; }
            @Override
            public Proyecto postularMicrocredito(String desc, double cap) { return barberiaResiliente; }
            @Override
            public void recibirNotificacionExito() {
                System.out.println("🔔 [Notificación] ¡Felicidades Juan! Tu barbería ha sido financiada.");
            }
        };

        // María y Carlos actúan como CoInversores en esta escena
        List<CoInversor> redDeSolidaridad = new ArrayList<>();
        redDeSolidaridad.add(() -> maria);
        redDeSolidaridad.add(() -> carlos);

        OtorgarMicrocreditoContext contextoRecuperacion = new OtorgarMicrocreditoContext(
            emprendedorRol, 
            redDeSolidaridad, 
            barberiaResiliente
        );
        
        contextoRecuperacion.ejecutarFinanciacion();

        System.out.println("\n========================================================");
        System.out.println("          AUDITORÍA DE SALDOS FINALES DE CONTROL        ");
        System.out.println("========================================================");
        // CORRECCIÓN: Se cambió .getBalance() por .getSaldo() para que coincida con el modelo de datos
        System.out.println("Balance Final Juan: $" + juan.cuenta().getSaldo());
        System.out.println("Balance Final María: $" + maria.cuenta().getSaldo());
        System.out.println("Balance Final Carlos: $" + carlos.cuenta().getSaldo());
        System.out.println("========================================================");
    }
}