package com.challenge.forohub.controller;

import com.challenge.forohub.domain.curso.Curso;
import com.challenge.forohub.domain.curso.dto.ActualizarCursoDTO;
import com.challenge.forohub.domain.curso.dto.CrearCursoDTO;
import com.challenge.forohub.domain.curso.dto.DetalleCursoDTO;
import com.challenge.forohub.domain.curso.repository.RepositoryCurso;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cursos")
@SecurityRequirement(name = "bearer-key")
public class CursoController {
    @Autowired
    private final RepositoryCurso repositoryCurso;

    public CursoController(RepositoryCurso repositoryCurso) {
        this.repositoryCurso = repositoryCurso;
    }

    // Crear un nuevo curso
    @PostMapping
    @Transactional
    public ResponseEntity<DetalleCursoDTO> crearCurso(@Valid @RequestBody CrearCursoDTO dto) {
        Curso curso = new Curso();
        curso.setName(dto.name());
        curso.setCategoria(dto.categoría());
        repositoryCurso.save(curso);
        DetalleCursoDTO detalle = new DetalleCursoDTO(curso.getId(), curso.getName(), curso.getCategoria());
        return ResponseEntity.ok(detalle);
    }

    // Obtener todos los cursos
    @GetMapping
    public List<DetalleCursoDTO> listarCursos() {
        return repositoryCurso.findAll()
                .stream()
                .map(c -> new DetalleCursoDTO(c.getId(), c.getName(), c.getCategoria()))
                .collect(Collectors.toList());
    }

    // Obtener curso por id
    @GetMapping("/{id}")
    public ResponseEntity<DetalleCursoDTO> obtenerCurso(@PathVariable Long id) {
        return repositoryCurso.findById(id)
                .map(c -> new DetalleCursoDTO(c.getId(), c.getName(), c.getCategoria()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Actualizar curso
    @PutMapping("/{id}")
    public ResponseEntity<DetalleCursoDTO> actualizarCurso(@PathVariable Long id,
                                                           @Valid @RequestBody ActualizarCursoDTO dto) {
        return repositoryCurso.findById(id)
                .map(curso -> {
                    curso.setName(dto.name());
                    curso.setCategoria(dto.categoría());
                    repositoryCurso.save(curso);
                    return new DetalleCursoDTO(curso.getId(), curso.getName(), curso.getCategoria());
                })
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable Long id) {
        return repositoryCurso.findById(id)
                .map(curso -> {
                    repositoryCurso.delete(curso);
                    return ResponseEntity.<Void>ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
