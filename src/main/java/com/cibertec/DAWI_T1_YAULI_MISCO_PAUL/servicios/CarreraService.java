package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Carrera;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.repositorios.CarreraRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarreraService {

    private final CarreraRepository carreraRepository;

    public CarreraService(CarreraRepository carreraRepository) {
        this.carreraRepository = carreraRepository;
    }

    public List<Carrera> listarTodas() {
        return carreraRepository.findAll();
    }

    public Optional<Carrera> buscarPorId(Long id) {
        return carreraRepository.findById(id);
    }
}
