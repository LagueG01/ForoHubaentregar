package com.challenge.forohub.domain.topico.repository;

import com.challenge.forohub.domain.topico.Topico;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    public boolean existsById(@NotNull Long aLong) {
    }
}
