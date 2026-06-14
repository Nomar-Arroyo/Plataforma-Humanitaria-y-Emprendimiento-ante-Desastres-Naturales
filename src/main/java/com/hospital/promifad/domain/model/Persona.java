package com.hospital.promifad.domain.model;

public record Persona(String id, String nombre, String tipoVulnerabilidad, CuentaSolidaria cuenta) {
    // El uso de 'record' en Java 16+ simplifica la creación de clases inmutables con getters automáticos.
    // Si necesitas lógica adicional, puedes agregar métodos aquí.
}