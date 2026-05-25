package com.inscripcion.service.impl;

import com.inscripcion.entity.Curso;
import com.inscripcion.entity.Inscripcion;
import com.inscripcion.repository.CursoRepository;
import com.inscripcion.repository.InscripcionRepository;
import com.inscripcion.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementación del servicio de inscripciones.
 */
@Service
public class InscripcionServiceImpl implements InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Override
    public List<Inscripcion> listarInscripciones() {
        return inscripcionRepository.findAll();
    }

    @Override
    public Inscripcion registrarInscripcion(String estudiante, Set<Long> cursoIds) {

        Set<Curso> cursos = new HashSet<>(cursoRepository.findAllById(cursoIds));

        double total = cursos.stream()
                .mapToDouble(Curso::getCosto)
                .sum();

        Inscripcion inscripcion = new Inscripcion();

        inscripcion.setEstudiante(estudiante);
        inscripcion.setFecha(LocalDate.now());
        inscripcion.setTotal(total);
        inscripcion.setCursos(cursos);

        return inscripcionRepository.save(inscripcion);
    }
}