package com.inscripcion.repository;

import com.inscripcion.entity.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Inscripcion.
 */
@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
}
