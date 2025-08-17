package com.challenge.forohub.domain.topico.dto;

import com.challenge.forohub.domain.topico.Estado;
import jakarta.validation.constraints.NotNull;

public record ActualizarTopicoDTO(
        @NotNull
        Long id,

        String titulo,

        String mensaje,

        Estado estado
) {

}
