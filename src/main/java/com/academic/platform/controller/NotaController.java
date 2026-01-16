package com.academic.platform.controller;

import com.academic.platform.dto.NotaDTO;
import com.academic.platform.service.NotaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
public class NotaController {

    private final NotaService notaService;

    @GetMapping
    public ResponseEntity<List<NotaDTO>> findAll() {
        List<NotaDTO> notas = notaService.findAll();
        return new ResponseEntity<>(notas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaDTO> findById(@PathVariable Long id) {
        NotaDTO nota = notaService.findById(id);
        return new ResponseEntity<>(nota, HttpStatus.OK);
    }

    @GetMapping("/alumno/{alumnoId}")
    public ResponseEntity<List<NotaDTO>> findByAlumno(@PathVariable Long alumnoId) {
        List<NotaDTO> notas = notaService.findByAlumno(alumnoId);
        return new ResponseEntity<>(notas, HttpStatus.OK);
    }

    @GetMapping("/materia/{materiaId}")
    public ResponseEntity<List<NotaDTO>> findByMateria(@PathVariable Long materiaId) {
        List<NotaDTO> notas = notaService.findByMateria(materiaId);
        return new ResponseEntity<>(notas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<NotaDTO> create(@Valid @RequestBody NotaDTO notaDTO) {
        NotaDTO createdNota = notaService.create(notaDTO);
        return new ResponseEntity<>(createdNota, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        notaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
