package com.challenge.forohub.domain.curso.dto;

import com.challenge.forohub.domain.curso.Categoría;
import com.challenge.forohub.domain.curso.Curso;

public record DetalleCursoDTO(
        Long id,
        String nombre,
        Categoría categoría,
        Boolean activo) {
    public DetalleCursoDTO(Curso curso) {
        this(
                curso.getId(),
                curso.getName(),
                curso.getCategoria(),
                curso.getActivo();
        )
    }
}
