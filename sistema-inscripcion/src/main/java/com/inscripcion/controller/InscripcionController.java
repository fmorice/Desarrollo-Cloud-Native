package com.inscripcion.controller;

import com.inscripcion.entity.Inscripcion;
import com.inscripcion.service.InscripcionService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;

/**
 * Controlador REST para la gestión de inscripciones.
 */
@RestController
@RequestMapping("/inscripciones")
public class InscripcionController {
    @Autowired
    private InscripcionService inscripcionService;

    /**
     * Endpoint para listar todas las inscripciones.
     */
    @GetMapping
    public List<Inscripcion> listarInscripciones() {
        return inscripcionService.listarInscripciones();
    }

    /**
     * Endpoint para registrar una inscripción de estudiante en cursos.
     * Calcula el total automáticamente.
     */
    @PostMapping
    public ResponseEntity<Inscripcion> registrarInscripcion(@RequestBody InscripcionRequest request) {
        Inscripcion inscripcion = inscripcionService.registrarInscripcion(request.getEstudiante(), request.getCursoIds());
        return ResponseEntity.ok(inscripcion);
    }

    /**
     * Clase interna para recibir el request de inscripción.
     */
    public static class InscripcionRequest {
        private String estudiante;
        private Set<Long> cursoIds;

        public String getEstudiante() {
            return estudiante;
        }

        public void setEstudiante(String estudiante) {
            this.estudiante = estudiante;
        }

        public Set<Long> getCursoIds() {
            return cursoIds;
        }

        public void setCursoIds(Set<Long> cursoIds) {
            this.cursoIds = cursoIds;
        }
    }
}
