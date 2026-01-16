package com.academic.platform.repository;

import com.academic.platform.entity.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    List<Nota> findByAlumnoId(Long alumnoId);

    List<Nota> findByMateriaId(Long materiaId);

    List<Nota> findByAlumnoIdAndMateriaId(Long alumnoId, Long materiaId);
}
