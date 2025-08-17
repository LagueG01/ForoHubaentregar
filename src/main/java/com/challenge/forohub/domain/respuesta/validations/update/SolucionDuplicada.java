package com.challenge.forohub.domain.respuesta.validations.update;

import com.challenge.forohub.domain.respuesta.Respuesta;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class SolucionDuplicada {
    /**
     * Valida que no haya otra respuesta marcada como solución en el mismo tópico
     *
     * @param respuesta Respuesta que se quiere marcar como solución
     */
    public void validar(Respuesta respuesta) {
        if (respuesta.getSolucion() != null && respuesta.getSolucion()) {
            boolean existeSolucion = respuestaRepository.findByTopicoId(respuesta.getTopico().getId(), null)
                    .stream()
                    .anyMatch(r -> Boolean.TRUE.equals(r.getSolucion()) && !r.getId().equals(respuesta.getId()));
            if (existeSolucion) {
                throw new ValidationException("Ya existe otra respuesta marcada como solución en este tópico");
            }
        }
    }
}
