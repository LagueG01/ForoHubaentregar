package com.challenge.forohub.domain.topico.dto;

import com.challenge.forohub.domain.topico.Estado;

import java.time.LocalDateTime;

public record DetalleTopicoDTO(
        Long id,
        String titulo,
        String mensaje,
        Long autorId,
        Estado estado,
        LocalDateTime fechaCreacion
) {
}
