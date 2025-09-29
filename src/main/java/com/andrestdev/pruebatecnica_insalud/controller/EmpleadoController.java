package com.andrestdev.pruebatecnica_insalud.controller;

import com.andrestdev.pruebatecnica_insalud.model.entities.Atencion;
import com.andrestdev.pruebatecnica_insalud.model.entities.Empleado;
import com.andrestdev.pruebatecnica_insalud.service.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    @GetMapping("/empleado")
    public ResponseEntity<List<Empleado>> listarEmpleados() {
        List<Empleado> empleados = empleadoService.listarEmpleados();
        return ResponseEntity.ok(empleados);
    }

    @GetMapping("/empleado/{id}")
    public ResponseEntity<Empleado> obtenerEmpleado(@PathVariable int id) {
        Optional<Empleado> empleado = empleadoService.obtenerEmpleadoPorId(id);
        if (empleado.isPresent()) {
            return ResponseEntity.ok(empleado.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/empleado")
    public ResponseEntity<Empleado> crearEmpleado(@RequestBody Empleado empleado) {
        return ResponseEntity.ok(empleadoService.crearEmpleado(empleado));
    }

    @PutMapping("/empleado/{id}")
    public ResponseEntity<Empleado> modificarEmpleado(@PathVariable int id, @RequestBody Empleado empleado) {
        Optional<Empleado> empleadoEncontrado = empleadoService.obtenerEmpleadoPorId(id);

        if (empleadoEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        empleado.setId(id);
        Empleado empleadoActualizado = empleadoService.modificarEmpleado(empleado);
        return ResponseEntity.ok(empleadoActualizado);
    }

    @DeleteMapping("/empleado/{id}")
    public ResponseEntity<Empleado> eliminarEmpleado(@PathVariable int id) {
        Optional<Empleado> empleado = empleadoService.obtenerEmpleadoPorId(id);
        if (empleado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Empleado empleadoEliminado = empleado.get();
        empleadoService.eliminarEmpleado(id);
        return ResponseEntity.ok(empleadoEliminado);
    }
}
