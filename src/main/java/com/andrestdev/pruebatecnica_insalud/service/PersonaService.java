package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.entities.Persona;

import java.util.List;
import java.util.Optional;

public interface PersonaService {

    public Persona crearPersona(Persona Persona);
    public Optional<Persona> obtenerPersonaPorId(int id);
    public Persona modificarPersona(Persona Persona);
    public void eliminarPersona(int id);
    public List<Persona> listarPersonas();
}
