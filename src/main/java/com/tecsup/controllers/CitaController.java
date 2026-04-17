package com.tecsup.controllers;

import com.tecsup.models.Cita;
import com.tecsup.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {
    @Autowired
    private CitaService service;

    @GetMapping
    public List<Cita> listar() {
        return service.listar();
    }

    @PostMapping
    public Cita guardar(@RequestBody Cita c) {
        return service.guardar(c);
    }

    @PutMapping("/{id}/estado")
    public Cita cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        return service.cambiarEstado(id, estado);
    }

    @GetMapping("/paciente/{id}")
    public List<Cita> buscarPorPaciente(@PathVariable Long id) {
        return service.buscarPorPaciente(id);
    }

    @GetMapping("/estado")
    public List<Cita> filtrar(@RequestParam String estado) {
        return service.filtrarPorEstado(estado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
