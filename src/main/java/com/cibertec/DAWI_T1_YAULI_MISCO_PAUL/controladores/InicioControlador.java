package com.cibertec.DAWI_T1_YAULI_MISCO_PAUL.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioControlador {

    @GetMapping("/")
    public String redirigirRaiz() {
        return "redirect:/alumnos";
    }
}
