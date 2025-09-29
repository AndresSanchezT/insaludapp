package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import com.andrestdev.pruebatecnica_insalud.model.repositories.AtencionRepository;
import com.andrestdev.pruebatecnica_insalud.service.AtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AtencionServiceImpl implements AtencionService {

    @Autowired
    private AtencionRepository atencionRepository;

    @Override
    public Atencion crearAtencion(Atencion atencion) {
        return atencionRepository.save(atencion);
    }

    @Override
    public Optional<Atencion> obtenerAtencionPorId(int id) {
        return atencionRepository.findById(id);
    }

    @Override
    public Atencion modificarAtencion(Atencion atencion) {
        return atencionRepository.save(atencion);
    }

    @Override
    public void eliminarAtencion(int id) {
            atencionRepository.deleteById(id);
    }

    @Override
    public List<Atencion> listarAtenciones() {
        return atencionRepository.findAll();
    }

    @Override
    public List<Atencion> listarAtencionesPorIdPaciente(int id) {
        return atencionRepository.findByEmpleado_Persona_Id(id);
    }

    @Override
    public List<Atencion> listarAtencionesPorIdEmpleado(int id) {
        return atencionRepository.findByEmpleado_Persona_Id(id);
    }
}
