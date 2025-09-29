package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Especialidad;
import com.andrestdev.pruebatecnica_insalud.model.repositories.EspecialidadRepository;
import com.andrestdev.pruebatecnica_insalud.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public Especialidad crearEspecialidad(Especialidad Especialidad) {
        return especialidadRepository.save(Especialidad);
    }

    @Override
    public Optional<Especialidad> obtenerEspecialidadPorId(int id) {
        return especialidadRepository.findById(id);
    }

    @Override
    public Especialidad modificarEspecialidad(Especialidad Especialidad) {
        return especialidadRepository.save(Especialidad);
    }

    @Override
    public void eliminarEspecialidad(int id) {
        especialidadRepository.deleteById(id);
    }

    @Override
    public List<Especialidad> listarEspecialidads() {
        return especialidadRepository.findAll();
    }
}
