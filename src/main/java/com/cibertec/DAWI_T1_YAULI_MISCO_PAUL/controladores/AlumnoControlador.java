package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.controladores;

import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.entidades.Alumno;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios.AlumnoService;
import com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.servicios.CarreraService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/alumnos")
public class AlumnoControlador {

    private final AlumnoService alumnoService;
    private final CarreraService carreraService;

    public AlumnoControlador(AlumnoService alumnoService, CarreraService carreraService) {
        this.alumnoService = alumnoService;
        this.carreraService = carreraService;
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("alumno", new Alumno());
        model.addAttribute("carreras", carreraService.listarTodas());
        return "alumno_nuevo";
    }

    @GetMapping
    public String listarAlumnos(Model model) {
        model.addAttribute("alumnos", alumnoService.listarTodos());
        return "alumnos_listar";
    }

    @PostMapping
    public String registrarAlumno(@ModelAttribute Alumno alumno, @RequestParam("carreraId") Long carreraId) {
        alumnoService.registrarAlumno(alumno, carreraId);
        return "redirect:/alumnos?exito";
    }
}
