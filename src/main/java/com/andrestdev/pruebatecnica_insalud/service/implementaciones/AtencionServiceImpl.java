package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.DTO.AtencionDto;
import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import com.andrestdev.pruebatecnica_insalud.model.repositories.AtencionRepository;
import com.andrestdev.pruebatecnica_insalud.service.AtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
        return atencionRepository.listarAtencionesPorIdPaciente(id);
    }

    @Override
    public List<Atencion> listarAtencionesPorIdEmpleado(int id) {
        return atencionRepository.findByEmpleado_Persona_Id(id);
    }

    private AtencionDto convertToDto(Atencion atencion) {
        AtencionDto dto = new AtencionDto();
        dto.setId(atencion.getId());
        dto.setFecha(atencion.getFecha());
        dto.setMotivo(atencion.getMotivo());
        dto.setEstado(atencion.getEstado().name());

        if (atencion.getPaciente() != null) {
            dto.setPacienteNombre(atencion.getPaciente().getPersona().getNombre());
        }

        if (atencion.getEmpleado() != null) {
            dto.setEmpleadoNombre(atencion.getEmpleado().getPersona().getNombre());
        }

        return dto;
    }

    @Override
    public Page<AtencionDto> obtenerAtencionesPaginadas(Pageable pageable) {

        Page<Atencion> atenciones = atencionRepository.atencionesPorPagina(pageable);

        List<AtencionDto> dtos = atenciones.getContent()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtos, pageable, atenciones.getTotalElements());
    }


    @Override
    public Page<AtencionDto> listarAtencionesPorIdPaciente(int idPaciente, Pageable pageable) {
        Page<Atencion> atenciones = atencionRepository.listarAtencionesPorIdPaciente(idPaciente, pageable);
        return atenciones.map(this::convertToDto);
    }
}
