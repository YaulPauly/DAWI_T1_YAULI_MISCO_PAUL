package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Alumno;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Carrera;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.repositorios.AlumnoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final CarreraService carreraService;

    public AlumnoService(AlumnoRepository alumnoRepository, CarreraService carreraService) {
        this.alumnoRepository = alumnoRepository;
        this.carreraService = carreraService;
    }

    public java.util.List<Alumno> listarTodos() {
        return alumnoRepository.findAll();
    }

    public Alumno registrarAlumno(Alumno alumno, Long carreraId) {
        Carrera carrera = carreraService.buscarPorId(carreraId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrera no encontrada"));
        alumno.setCarrera(carrera);
        return alumnoRepository.save(alumno);
    }
}
