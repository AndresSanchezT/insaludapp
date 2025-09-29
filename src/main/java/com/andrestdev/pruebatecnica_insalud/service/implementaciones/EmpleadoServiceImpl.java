package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Empleado;
import com.andrestdev.pruebatecnica_insalud.model.repositories.EmpleadoRepository;
import com.andrestdev.pruebatecnica_insalud.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public Empleado crearEmpleado(Empleado Empleado) {
        return empleadoRepository.save(Empleado);
    }

    @Override
    public Optional<Empleado> obtenerEmpleadoPorId(int id) {
        return empleadoRepository.findById(id);
    }

    @Override
    public Empleado modificarEmpleado(Empleado Empleado) {
        return empleadoRepository.save(Empleado);
    }

    @Override
    public void eliminarEmpleado(int id) {
            empleadoRepository.deleteById(id);
    }

    @Override
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }
}
