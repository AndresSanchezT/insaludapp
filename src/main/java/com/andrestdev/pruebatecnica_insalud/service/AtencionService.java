package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.DTO.AtencionDto;
import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface AtencionService {


    public Atencion crearAtencion(Atencion atencion);
    public Optional<Atencion> obtenerAtencionPorId(int id);
    public Atencion modificarAtencion(Atencion atencion);
    public void eliminarAtencion(int id);
    public List<Atencion> listarAtenciones();
    public List<Atencion> listarAtencionesPorIdPaciente(int id);
    public List<Atencion> listarAtencionesPorIdEmpleado(int id);

    public Page<AtencionDto> obtenerAtencionesPaginadas(Pageable pageable);
    public Page<AtencionDto> listarAtencionesPorIdPaciente(int idPaciente, Pageable pageable);
}
