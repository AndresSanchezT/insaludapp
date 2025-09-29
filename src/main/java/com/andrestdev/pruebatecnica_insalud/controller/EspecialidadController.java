package com.andrestdev.pruebatecnica_insalud.controller;

import com.andrestdev.pruebatecnica_insalud.model.entities.Especialidad;
import com.andrestdev.pruebatecnica_insalud.model.entities.Especialidad;
import com.andrestdev.pruebatecnica_insalud.model.repositories.EspecialidadRepository;
import com.andrestdev.pruebatecnica_insalud.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api")
public class EspecialidadController {
    
    @Autowired
    private EspecialidadService especialidadService;

    @GetMapping("/especialidad")
    public ResponseEntity<List<Especialidad>> listarEspecialidades() {
        List<Especialidad> especialidades = especialidadService.listarEspecialidads();
        return ResponseEntity.ok(especialidades);
    }

    @GetMapping("/especialidad/{id}")
    public ResponseEntity<Especialidad> obtenerEspecialidad(@PathVariable int id) {
        Optional<Especialidad> especialidad = especialidadService.obtenerEspecialidadPorId(id);
        if (especialidad.isPresent()) {
            return ResponseEntity.ok(especialidad.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/especialidad")
    public ResponseEntity<Especialidad> crearEspecialidad(@RequestBody Especialidad especialidad) {
        return ResponseEntity.ok(especialidadService.crearEspecialidad(especialidad));
    }

    @PutMapping("/Especialidads/{id}")
    public ResponseEntity<Especialidad> modificarEspecialidad(@PathVariable int id, @RequestBody Especialidad especialidad) {
        Optional<Especialidad> especialidadEncontrado = especialidadService.obtenerEspecialidadPorId(id);

        if (especialidadEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        especialidad.setId(id);
        Especialidad especialidadActualizado = especialidadService.modificarEspecialidad(especialidad);
        return ResponseEntity.ok(especialidadActualizado);
    }

    @DeleteMapping("/especialidad/{id}")
    public ResponseEntity<Especialidad> eliminarEspecialidad(@PathVariable int id) {
        Optional<Especialidad> especialidad = especialidadService.obtenerEspecialidadPorId(id);
        if (especialidad.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Especialidad especialidadEliminado = especialidad.get();
        especialidadService.eliminarEspecialidad(id);
        return ResponseEntity.ok(especialidadEliminado);
    }
}
