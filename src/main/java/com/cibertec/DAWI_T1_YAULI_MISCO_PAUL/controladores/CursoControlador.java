package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.controladores;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Carrera;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Curso;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios.CarreraService;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/cursos")
public class CursoControlador {

    private final CursoService cursoService;
    private final CarreraService carreraService;

    public CursoControlador(CursoService cursoService, CarreraService carreraService) {
        this.cursoService = cursoService;
        this.carreraService = carreraService;
    }

    @GetMapping
    public String listarCursos(
            @RequestParam(value = "nombreCarrera", required = false) String nombreCarrera,
            @RequestParam(value = "carreraId", required = false) Long carreraId,
            Model model) {

        List<Curso> cursos;
        if (carreraId != null) {
            cursos = cursoService.buscarPorCarreraId(carreraId);
        } else if (nombreCarrera != null && !nombreCarrera.isBlank()) {
            cursos = cursoService.buscarPorNombreCarrera(nombreCarrera);
        } else {
            cursos = cursoService.listarTodos();
        }

        model.addAttribute("cursos", cursos);
        model.addAttribute("carreras", carreraService.listarTodas());
        model.addAttribute("nombreCarrera", nombreCarrera);
        model.addAttribute("carreraId", carreraId);
        return "curso_listar";
    }
}
