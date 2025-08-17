package com.challenge.forohub.domain.respuesta.dto;

import jakarta.validation.constraints.NotNull;

public record ActualizarRespuestaDTO(
        @NotNull
        Long id,

        String mensaje,

        Boolean solucion
) {
}
