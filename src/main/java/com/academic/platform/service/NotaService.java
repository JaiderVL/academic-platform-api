package com.academic.platform.service;

import com.academic.platform.dto.NotaDTO;
import com.academic.platform.entity.Alumno;
import com.academic.platform.entity.Materia;
import com.academic.platform.entity.Nota;
import com.academic.platform.exception.ResourceNotFoundException;
import com.academic.platform.repository.AlumnoRepository;
import com.academic.platform.repository.MateriaRepository;
import com.academic.platform.repository.NotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotaService {

    private final NotaRepository notaRepository;
    private final AlumnoRepository alumnoRepository;
    private final MateriaRepository materiaRepository;

    @Transactional(readOnly = true)
    public List<NotaDTO> findAll() {
        return notaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public NotaDTO findById(Long id) {
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nota", "id", id));
        return convertToDTO(nota);
    }

    @Transactional(readOnly = true)
    public List<NotaDTO> findByAlumno(Long alumnoId) {
        if (!alumnoRepository.existsById(alumnoId)) {
            throw new ResourceNotFoundException("Alumno", "id", alumnoId);
        }

        return notaRepository.findByAlumnoId(alumnoId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NotaDTO> findByMateria(Long materiaId) {
        if (!materiaRepository.existsById(materiaId)) {
            throw new ResourceNotFoundException("Materia", "id", materiaId);
        }

        return notaRepository.findByMateriaId(materiaId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public NotaDTO create(NotaDTO dto) {
        Alumno alumno = alumnoRepository.findById(dto.getAlumnoId())
                .orElseThrow(() -> new ResourceNotFoundException("Alumno", "id", dto.getAlumnoId()));

        Materia materia = materiaRepository.findById(dto.getMateriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Materia", "id", dto.getMateriaId()));

        Nota nota = Nota.builder()
                .alumno(alumno)
                .materia(materia)
                .valor(dto.getValor())
                .fechaRegistro(dto.getFechaRegistro())
                .build();

        Nota savedNota = notaRepository.save(nota);

        return convertToDTO(savedNota);
    }

    @Transactional
    public void delete(Long id) {
        if (!notaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Nota", "id", id);
        }
        notaRepository.deleteById(id);
    }

    private NotaDTO convertToDTO(Nota nota) {
        return NotaDTO.builder()
                .id(nota.getId())
                .alumnoId(nota.getAlumno().getId())
                .alumnoNombre(nota.getAlumno().getNombre() + " " + nota.getAlumno().getApellido())
                .materiaId(nota.getMateria().getId())
                .materiaNombre(nota.getMateria().getNombre())
                .valor(nota.getValor())
                .fechaRegistro(nota.getFechaRegistro())
                .createdAt(nota.getCreatedAt())
                .build();
    }
}
