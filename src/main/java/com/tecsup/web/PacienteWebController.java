package com.tecsup.web;

import com.tecsup.models.Paciente;
import com.tecsup.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PacienteWebController {

    @Autowired
    private PacienteService service;

    @GetMapping("/pacientes")
    public String listar(Model model) {
        model.addAttribute("pacientes", service.listar());
        return "pacientes";
    }

    @PostMapping("/pacientes/guardar")
    public String guardar(Paciente p) {
        service.guardar(p);
        return "redirect:/pacientes";
    }
}
