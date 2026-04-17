package com.tecsup.web;

import com.tecsup.models.Cita;
import com.tecsup.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CItaWebController {
    @Autowired
    private CitaService service;

    @GetMapping("/citas")
    public String listar(Model model) {
        model.addAttribute("citas", service.listar());
        return "citas";
    }

    @PostMapping("/citas/guardar")
    public String guardar(Cita c) {
        service.guardar(c);
        return "redirect:/citas";
    }
}
