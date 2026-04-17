package com.tecsup.service;

import com.tecsup.models.Paciente;
import com.tecsup.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {
    @Autowired
    private PacienteRepository repo;

    public List<Paciente> listar() {
        return repo.findAll();
    }

    public Paciente guardar(Paciente p) {
        return repo.save(p);
    }

    public Paciente obtener(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
    }

    public Paciente actualizar(Long id, @org.jetbrains.annotations.NotNull Paciente nuevo) {
        Paciente p = obtener(id);
        p.setNombre(nuevo.getNombre());
        p.setApellido(nuevo.getApellido());
        p.setDni(nuevo.getDni());
        p.setTelefono(nuevo.getTelefono());
        return repo.save(p);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
