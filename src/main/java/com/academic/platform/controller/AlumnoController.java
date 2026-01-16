package com.academic.platform.controller;

import com.academic.platform.dto.AlumnoDTO;
import com.academic.platform.service.AlumnoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alumnos")
@RequiredArgsConstructor
public class AlumnoController {

    private final AlumnoService alumnoService;

    @GetMapping
    public ResponseEntity<List<AlumnoDTO>> findAll() {
        List<AlumnoDTO> alumnos = alumnoService.findAll();
        return new ResponseEntity<>(alumnos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlumnoDTO> findById(@PathVariable Long id) {
        AlumnoDTO alumno = alumnoService.findById(id);
        return new ResponseEntity<>(alumno, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<AlumnoDTO> create(@Valid @RequestBody AlumnoDTO alumnoDTO) {
        AlumnoDTO createdAlumno = alumnoService.create(alumnoDTO);
        return new ResponseEntity<>(createdAlumno, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlumnoDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody AlumnoDTO alumnoDTO) {

        AlumnoDTO updatedAlumno = alumnoService.update(id, alumnoDTO);
        return new ResponseEntity<>(updatedAlumno, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        alumnoService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
