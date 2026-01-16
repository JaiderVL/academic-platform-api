package com.academic.platform.controller;

import com.academic.platform.dto.MateriaDTO;
import com.academic.platform.service.MateriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
@RequiredArgsConstructor
public class MateriaController {

    private final MateriaService materiaService;

    @GetMapping
    public ResponseEntity<List<MateriaDTO>> findAll() {
        List<MateriaDTO> materias = materiaService.findAll();
        return new ResponseEntity<>(materias, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MateriaDTO> findById(@PathVariable Long id) {
        MateriaDTO materia = materiaService.findById(id);
        return new ResponseEntity<>(materia, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<MateriaDTO> create(@Valid @RequestBody MateriaDTO materiaDTO) {
        MateriaDTO createdMateria = materiaService.create(materiaDTO);
        return new ResponseEntity<>(createdMateria, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MateriaDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody MateriaDTO materiaDTO) {

        MateriaDTO updatedMateria = materiaService.update(id, materiaDTO);
        return new ResponseEntity<>(updatedMateria, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        materiaService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
