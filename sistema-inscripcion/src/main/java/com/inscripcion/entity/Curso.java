package com.inscripcion.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

/**
 * Entidad que representa un curso virtual.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String instructor;
    private int duracion; // en horas
    private double costo;

    public double getCosto() {
        return costo;
    }

    @ManyToMany(mappedBy = "cursos")
    private Set<Inscripcion> inscripciones;
}
