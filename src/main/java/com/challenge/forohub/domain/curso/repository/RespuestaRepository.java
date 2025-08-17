package com.challenge.forohub.domain.curso.repository;

import com.challenge.forohub.domain.respuesta.Respuesta;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    // Obtener respuestas de los tópicos
    Page<Respuesta> findAllByTopicoId(Long topicoId, Pageable pageable);

    // Obtener respuestas de los usuarios
    Page<Respuesta> findAllByUsuarioId(Long usuarioId, Pageable pageable);

    Respuesta getReferenceByTopicoId(Long id);

    Respuesta getReferenceById(Long id);
}
