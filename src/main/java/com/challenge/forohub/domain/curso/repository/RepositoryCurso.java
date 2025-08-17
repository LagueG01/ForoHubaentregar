package com.challenge.forohub.domain.curso.repository;

import com.challenge.forohub.domain.curso.Curso;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface RepositoryCurso extends JpaRepository<Curso, Long> {
    Page<Curso> findAllByActivoTrue(Pageable pageable)
}
