package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.repositorios;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByCarreraId(Long carreraId);
    List<Curso> findByCarrera_NombreCarreraContainingIgnoreCase(String nombreCarrera);
}
