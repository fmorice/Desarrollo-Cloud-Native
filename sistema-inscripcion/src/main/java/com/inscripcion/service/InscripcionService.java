package com.inscripcion.service;

import com.inscripcion.entity.Inscripcion;
import java.util.List;
import java.util.Set;

/**
 * Servicio para la gestión de inscripciones.
 */
public interface InscripcionService {
    List<Inscripcion> listarInscripciones();
    Inscripcion registrarInscripcion(String estudiante, Set<Long> cursoIds);
}
