package com.challenge.forohub.domain.respuesta;

import com.challenge.forohub.domain.topico.Topico;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity

public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensaje;

    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private Boolean solucion = false;

    @ManyToOne
    private Topico topico;

    @ManyToOne
    private Usuario autor;

    public LocalDateTime getUltimaActualizacion() {
    }

    public Boolean getBorrado() {
    }

    public Thread getUsuario() {
    }
}
