package com.andrestdev.pruebatecnica_insalud.controller;

import com.andrestdev.pruebatecnica_insalud.model.entities.Especialidad;
import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;
import com.andrestdev.pruebatecnica_insalud.service.EspecialidadService;
import com.andrestdev.pruebatecnica_insalud.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api")
public class PacienteController {
    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/paciente")
    public ResponseEntity<List<Paciente>> listarPacientes() {
        List<Paciente> pacientes = pacienteService.listarPacientes();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/paciente/{id}")
    public ResponseEntity<Paciente> obtenerPaciente(@PathVariable int id) {
        Optional<Paciente> pacienteOpt = pacienteService.obtenerPacientePorId(id);
        if (pacienteOpt.isPresent()) {
            return ResponseEntity.ok(pacienteOpt.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/paciente")
    public ResponseEntity<Paciente> crearPaciente(@RequestBody Paciente paciente) {
        return ResponseEntity.ok(pacienteService.crearPaciente(paciente));
    }

    @PutMapping("/paciente/{id}")
    public ResponseEntity<Paciente> modificarPaciente(@PathVariable int id, @RequestBody Paciente paciente) {
        Optional<Paciente> pacienteOpt = pacienteService.obtenerPacientePorId(id);

        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        paciente.setId(id);
        Paciente pacienteActualizado = pacienteService.modificarPaciente(paciente);
        return ResponseEntity.ok(pacienteActualizado);
    }

    @DeleteMapping("/paciente/{id}")
    public ResponseEntity<Paciente> eliminarPaciente(@PathVariable int id) {
        Optional<Paciente> pacienteOpt = pacienteService.obtenerPacientePorId(id);
        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Paciente pacienteEliminado = pacienteOpt.get();
        pacienteService.eliminarPaciente(id);
        return ResponseEntity.ok(pacienteEliminado);
    }
}

