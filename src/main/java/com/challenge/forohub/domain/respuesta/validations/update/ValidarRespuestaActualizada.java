package com.challenge.forohub.domain.respuesta.validations.update;

import com.challenge.forohub.domain.respuesta.Respuesta;
import jakarta.validation.ValidationException;

public interface ValidarRespuestaActualizada {
    /**
     * Valida que la respuesta que se quiere actualizar cumpla las reglas de negocio.
     *
     * @param respuesta Respuesta que se desea actualizar
     * @throws ValidationException si no cumple alguna regla
     */
    void validar(Respuesta respuesta) throws ValidationException;
}
