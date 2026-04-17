package com.tecsup.service;

import com.tecsup.models.Cita;
import com.tecsup.models.Medico;
import com.tecsup.models.Paciente;
import com.tecsup.repository.CitaRepository;
import com.tecsup.repository.MedicoRepository;
import com.tecsup.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {
    @Autowired
    private CitaRepository citaRepo;

    @Autowired
    private PacienteRepository pacienteRepo;

    @Autowired
    private MedicoRepository medicoRepo;

    public List<Cita> listar() {
        return citaRepo.findAll();
    }

    public Cita guardar(Cita cita) {

        Paciente paciente = pacienteRepo.findById(cita.getPaciente().getId())
                .orElseThrow(() -> new RuntimeException("Paciente no existe"));

        Medico medico = medicoRepo.findById(cita.getMedico().getId())
                .orElseThrow(() -> new RuntimeException("Medico no existe"));

        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setEstado("Pendiente");

        return citaRepo.save(cita);
    }

    public Cita cambiarEstado(Long id, String estado) {
        Cita c = citaRepo.findById(id).orElseThrow();
        c.setEstado(estado);
        return citaRepo.save(c);
    }

    public List<Cita> buscarPorPaciente(Long id) {
        return citaRepo.findByPacienteId(id);
    }

    public List<Cita> filtrarPorEstado(String estado) {
        return citaRepo.findByEstado(estado);
    }

    public void eliminar(Long id) {
        citaRepo.deleteById(id);
    }
}

