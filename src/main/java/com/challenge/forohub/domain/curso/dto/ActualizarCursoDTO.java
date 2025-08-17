package com.challenge.forohub.domain.curso.dto;


import com.challenge.forohub.domain.curso.Categoría;

public record ActualizarCursoDTO(
        String name,
        Categoría categoría,
        Boolean activo
) {
}
