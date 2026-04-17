package com.tecsup.service;

import com.tecsup.models.Especialidad;
import com.tecsup.repository.EspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EspecialidadService {
    @Autowired
    private EspecialidadRepository repo;

    public List<Especialidad> listar() {
        return repo.findAll();
    }

    public Especialidad guardar(Especialidad e) {
        return repo.save(e);
    }

    public Especialidad obtener(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Especialidad actualizar(Long id, Especialidad nueva) {
        Especialidad e = obtener(id);
        e.setNombre(nueva.getNombre());
        return repo.save(e);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
