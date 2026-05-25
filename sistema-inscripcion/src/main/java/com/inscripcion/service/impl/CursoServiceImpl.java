package com.inscripcion.service.impl;

import com.inscripcion.entity.Curso;
import com.inscripcion.repository.CursoRepository;
import com.inscripcion.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Implementación del servicio de cursos.
 */
@Service
public class CursoServiceImpl implements CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    @Override
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso agregarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }
}
