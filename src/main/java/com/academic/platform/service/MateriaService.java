package com.academic.platform.service;

import com.academic.platform.dto.MateriaDTO;
import com.academic.platform.entity.Materia;
import com.academic.platform.exception.BusinessException;
import com.academic.platform.exception.ResourceNotFoundException;
import com.academic.platform.repository.MateriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MateriaService {

    private final MateriaRepository materiaRepository;

    @Transactional(readOnly = true)
    public List<MateriaDTO> findAll() {
        return materiaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MateriaDTO findById(Long id) {
        Materia materia = materiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia", "id", id));
        return convertToDTO(materia);
    }

    @Transactional
    public MateriaDTO create(MateriaDTO dto) {
        if (materiaRepository.existsByCodigo(dto.getCodigo())) {
            throw new BusinessException("Ya existe una materia con el código: " + dto.getCodigo());
        }

        Materia materia = convertToEntity(dto);
        Materia savedMateria = materiaRepository.save(materia);
        return convertToDTO(savedMateria);
    }

    @Transactional
    public MateriaDTO update(Long id, MateriaDTO dto) {
        Materia materia = materiaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia", "id", id));

        if (!materia.getCodigo().equals(dto.getCodigo()) &&
                materiaRepository.existsByCodigo(dto.getCodigo())) {
            throw new BusinessException("Ya existe una materia con el código: " + dto.getCodigo());
        }

        materia.setNombre(dto.getNombre());
        materia.setCodigo(dto.getCodigo());
        materia.setCreditos(dto.getCreditos());

        Materia updatedMateria = materiaRepository.save(materia);
        return convertToDTO(updatedMateria);
    }

    @Transactional
    public void delete(Long id) {
        if (!materiaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Materia", "id", id);
        }
        materiaRepository.deleteById(id);
    }

    private MateriaDTO convertToDTO(Materia materia) {
        return MateriaDTO.builder()
                .id(materia.getId())
                .nombre(materia.getNombre())
                .codigo(materia.getCodigo())
                .creditos(materia.getCreditos())
                .createdAt(materia.getCreatedAt())
                .updatedAt(materia.getUpdatedAt())
                .build();
    }

    private Materia convertToEntity(MateriaDTO dto) {
        return Materia.builder()
                .nombre(dto.getNombre())
                .codigo(dto.getCodigo())
                .creditos(dto.getCreditos())
                .build();
    }
}
