package com.inscripcion.controller;

import com.inscripcion.entity.Curso;
import com.inscripcion.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST para la gestión de cursos.
 */
@RestController
@RequestMapping("/cursos")
public class CursoController {
    @Autowired
    private CursoService cursoService;

    /**
     * Endpoint para listar todos los cursos.
     */
    @GetMapping
    public List<Curso> listarCursos() {
        return cursoService.listarCursos();
    }

    /**
     * Endpoint para agregar un nuevo curso.
     */
    @PostMapping
    public ResponseEntity<Curso> agregarCurso(@RequestBody Curso curso) {
        Curso nuevo = cursoService.agregarCurso(curso);
        return ResponseEntity.ok(nuevo);
    }
}
