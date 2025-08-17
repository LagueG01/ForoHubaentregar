package com.challenge.forohub.domain.respuesta.validations.create;

import com.challenge.forohub.domain.respuesta.dto.CrearRespuestaDTO;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RespuestaUsuarioValida {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public void validar(CrearRespuestaDTO dto) {
        if (dto.autorId() == null) {
            throw new ValidationException("El id del usuario es obligatorio para registrar una respuesta");
        }

        boolean existeUsuario = usuarioRepository.existsById(dto.autorId());
        if (!existeUsuario) {
            throw new ValidationException("El usuario con id " + dto.autorId() + " no existe");
        }
    }
}
