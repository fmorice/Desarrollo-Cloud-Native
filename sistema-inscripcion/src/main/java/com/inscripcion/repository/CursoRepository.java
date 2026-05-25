package com.inscripcion.repository;

import com.inscripcion.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Curso.
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}
