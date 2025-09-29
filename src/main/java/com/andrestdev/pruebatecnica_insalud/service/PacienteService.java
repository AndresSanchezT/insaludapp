package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteService {

    public Paciente crearPaciente(Paciente Paciente);
    public Optional<Paciente> obtenerPacientePorId(int id);
    public Paciente modificarPaciente(Paciente Paciente);
    public void eliminarPaciente(int id);
    public List<Paciente> listarPacientes();
}
