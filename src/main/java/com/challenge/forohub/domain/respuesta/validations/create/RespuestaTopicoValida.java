package com.challenge.forohub.domain.respuesta.validations.create;

import com.challenge.forohub.domain.respuesta.dto.CrearRespuestaDTO;
import com.challenge.forohub.domain.topico.repository.TopicoRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;

public class RespuestaTopicoValida {
    @Autowired
    private TopicoRepository topicoRepository;

    public void validar(CrearRespuestaDTO dto) {
        if (dto.topicoId() == null) {
            throw new ValidationException("El id del tópico es obligatorio para registrar una respuesta");
        }

        boolean existeTopico = topicoRepository.existsById(dto.topicoId());
        if (!existeTopico) {
            throw new ValidationException("El tópico con id " + dto.topicoId() + " no existe");
        }
    }
}
