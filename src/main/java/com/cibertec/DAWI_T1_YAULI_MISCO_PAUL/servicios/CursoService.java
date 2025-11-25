package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Curso;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.repositorios.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public List<Curso> buscarPorCarreraId(Long carreraId) {
        return cursoRepository.findByCarreraId(carreraId);
    }

    public List<Curso> buscarPorNombreCarrera(String nombre) {
        return cursoRepository.findByCarrera_NombreCarreraContainingIgnoreCase(nombre);
    }
}
