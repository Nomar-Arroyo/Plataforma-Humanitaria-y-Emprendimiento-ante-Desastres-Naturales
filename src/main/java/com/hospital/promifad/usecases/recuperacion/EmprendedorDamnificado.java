// EmprendedorDamnificado.java
package com.hospital.promifad.usecases.recuperacion;

import com.hospital.promifad.domain.model.Persona;
import com.hospital.promifad.domain.model.Proyecto;

public interface EmprendedorDamnificado {
    Persona getDatosPersona();
    Proyecto postularMicrocredito(String desc, double cap);
    void recibirNotificacionExito();
}