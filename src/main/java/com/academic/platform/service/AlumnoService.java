package com.academic.platform.service;

import com.academic.platform.dto.AlumnoDTO;
import com.academic.platform.entity.Alumno;
import com.academic.platform.exception.BusinessException;
import com.academic.platform.exception.ResourceNotFoundException;
import com.academic.platform.repository.AlumnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;

    @Transactional(readOnly = true)
    public List<AlumnoDTO> findAll() {
        return alumnoRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AlumnoDTO findById(Long id) {
        Alumno alumno = alumnoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alumno", "id", id));

        return convertToDTO(alumno);
    }

    @Transactional
    public AlumnoDTO create(AlumnoDTO dto) {
        if (alumnoRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un alumno con el email: " + dto.getEmail());
        }

        Alumno alumno = convertToEntity(dto);
        Alumno savedAlumno = alumnoRepository.save(alumno);

        return convertToDTO(savedAlumno);
    }

    @Transactional
    public AlumnoDTO update(Long id, AlumnoDTO dto) {
        Alumno alumno = alumnoRepository.findById(id == null ? 0 : id)
                .orElseThrow(() -> new ResourceNotFoundException("Alumno", "id", id));

        if (!alumno.getEmail().equals(dto.getEmail()) &&
                alumnoRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un alumno con el email: " + dto.getEmail());
        }

        alumno.setNombre(dto.getNombre());
        alumno.setApellido(dto.getApellido());
        alumno.setEmail(dto.getEmail());
        alumno.setFechaNacimiento(dto.getFechaNacimiento());

        Alumno updatedAlumno = alumnoRepository.save(alumno);

        return convertToDTO(updatedAlumno);
    }

    @Transactional
    public void delete(Long id) {
        if (!alumnoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Alumno", "id", id);
        }

        alumnoRepository.deleteById(id);
    }

    private AlumnoDTO convertToDTO(Alumno alumno) {
        return AlumnoDTO.builder()
                .id(alumno.getId())
                .nombre(alumno.getNombre())
                .apellido(alumno.getApellido())
                .email(alumno.getEmail())
                .fechaNacimiento(alumno.getFechaNacimiento())
                .createdAt(alumno.getCreatedAt())
                .updatedAt(alumno.getUpdatedAt())
                .build();
    }

    private Alumno convertToEntity(AlumnoDTO dto) {
        return Alumno.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .fechaNacimiento(dto.getFechaNacimiento())
                .build();
    }
}
