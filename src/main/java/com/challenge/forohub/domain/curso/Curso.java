package com.challenge.forohub.domain.curso;

import com.challenge.forohub.domain.curso.dto.ActualizarCursoDTO;
import com.challenge.forohub.domain.curso.dto.CrearCursoDTO;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity(name = "curso")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cursos")
@EqualsAndHashCode
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Categoría categoria;
    private Boolean activo;

    public Curso(CrearCursoDTO crearCursoDTO) {
        this.name = crearCursoDTO.name();
        this.categoria = crearCursoDTO.categoría();
        this.activo = true;

    }

    public void actualizarCurso(ActualizarCursoDTO actualizarCursoDTO) {
        if (actualizarCursoDTO.name() != null) {
            this.name = actualizarCursoDTO.name();
        }
        if (actualizarCursoDTO.categoría() != null) {
            this.categoria = actualizarCursoDTO.categoría();
        }
        if (actualizarCursoDTO.activo() != null) {
            this.activo = actualizarCursoDTO.activo();
        }
    }

    public void eliminarCurso() {
        this.activo = false;
    }
}
