package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.entities.Empleado;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService {

    public Empleado crearEmpleado(Empleado Empleado);
    public Optional<Empleado> obtenerEmpleadoPorId(int id);
    public Empleado modificarEmpleado(Empleado Empleado);
    public void eliminarEmpleado(int id);
    public List<Empleado> listarEmpleados();
}
