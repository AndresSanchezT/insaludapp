package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.entities.Especialidad;

import java.util.List;
import java.util.Optional;

public interface EspecialidadService {

    public Especialidad crearEspecialidad(Especialidad Especialidad);
    public Optional<Especialidad> obtenerEspecialidadPorId(int id);
    public Especialidad modificarEspecialidad(Especialidad Especialidad);
    public void eliminarEspecialidad(int id);
    public List<Especialidad> listarEspecialidads();
}
