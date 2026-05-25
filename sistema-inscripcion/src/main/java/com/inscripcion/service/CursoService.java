package com.inscripcion.service;

import com.inscripcion.entity.Curso;
import java.util.List;

/**
 * Servicio para la gestión de cursos.
 */
public interface CursoService {
    List<Curso> listarCursos();
    Curso agregarCurso(Curso curso);
}
