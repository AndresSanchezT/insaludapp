package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;
import com.andrestdev.pruebatecnica_insalud.model.repositories.PacienteRepository;
import com.andrestdev.pruebatecnica_insalud.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Paciente crearPaciente(Paciente Paciente) {
        return pacienteRepository.save(Paciente);
    }

    @Override
    public Optional<Paciente> obtenerPacientePorId(int id) {
        return pacienteRepository.findById(id);
    }

    @Override
    public Paciente modificarPaciente(Paciente Paciente) {
        return pacienteRepository.save(Paciente);
    }

    @Override
    public void eliminarPaciente(int id) {
        pacienteRepository.deleteById(id);
    }

    @Override
    public List<Paciente> listarPacientes() {
        return pacienteRepository.findAll();
    }
}
