package com.tecsup.controllers;

import com.tecsup.models.Especialidad;
import com.tecsup.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadController {
    @Autowired
    private EspecialidadService service;

    @GetMapping
    public List<Especialidad> listar() {
        return service.listar();
    }

    @PostMapping
    public Especialidad guardar(@RequestBody Especialidad e) {
        return service.guardar(e);
    }

    @PutMapping("/{id}")
    public Especialidad actualizar(@PathVariable Long id, @RequestBody Especialidad e) {
        return service.actualizar(id, e);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
