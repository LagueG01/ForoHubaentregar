package com.challenge.forohub.domain.curso.dto;

import com.challenge.forohub.domain.curso.Categoría;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CrearCursoDTO(
        @NotBlank(message = "El nombre del curso es obligatorio")
        String name,

        @NotNull(message = "La categoría del curso es obligatoria") Categoría categoría {

}
