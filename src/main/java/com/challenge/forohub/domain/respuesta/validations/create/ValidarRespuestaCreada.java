package com.challenge.forohub.domain.respuesta.validations.create;

import com.challenge.forohub.domain.respuesta.dto.CrearRespuestaDTO;
import jakarta.validation.ValidationException;

public interface ValidarRespuestaCreada {
    /**
     * Valida que la respuesta que se quiere crear cumpla las reglas de negocio.
     *
     * @param dto DTO con los datos de la respuesta a crear.
     * @throws ValidationException si no cumple alguna validación
     */
    void validar(CrearRespuestaDTO dto) throws ValidationException;
}
