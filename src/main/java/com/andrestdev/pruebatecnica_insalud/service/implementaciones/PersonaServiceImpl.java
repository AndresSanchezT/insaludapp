package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Persona;
import com.andrestdev.pruebatecnica_insalud.model.repositories.PersonaRepository;
import com.andrestdev.pruebatecnica_insalud.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public Persona crearPersona(Persona Persona) {
        return personaRepository.save(Persona);
    }

    @Override
    public Optional<Persona> obtenerPersonaPorId(int id) {
        return personaRepository.findById(id);
    }

    @Override
    public Persona modificarPersona(Persona Persona) {
        return personaRepository.save(Persona);
    }

    @Override
    public void eliminarPersona(int id) {
        personaRepository.deleteById(id);
    }

    @Override
    public List<Persona> listarPersonas() {
        return personaRepository.findAll();
    }
}
