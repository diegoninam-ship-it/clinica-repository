package com.tecsup.service;

import com.tecsup.models.Medico;
import com.tecsup.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {
    @Autowired
    private MedicoRepository repo;

    public List<Medico> listar() {
        return repo.findAll();
    }

    public Medico guardar(Medico m) {
        return repo.save(m);
    }

    public Medico obtener(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Medico actualizar(Long id, Medico nuevo) {
        Medico m = obtener(id);
        m.setNombre(nuevo.getNombre());
        m.setEspecialidad(nuevo.getEspecialidad());
        return repo.save(m);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
