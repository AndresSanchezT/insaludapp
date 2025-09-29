package com.andrestdev.pruebatecnica_insalud.controller;

import com.andrestdev.pruebatecnica_insalud.model.entities.Paciente;
import com.andrestdev.pruebatecnica_insalud.model.entities.Persona;
import com.andrestdev.pruebatecnica_insalud.service.PacienteService;
import com.andrestdev.pruebatecnica_insalud.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping("/persona")
    public ResponseEntity<List<Persona>> listarPersonas() {
        List<Persona> personas = personaService.listarPersonas();
        return ResponseEntity.ok(personas);
    }

    @GetMapping("/persona/{id}")
    public ResponseEntity<Persona> obtenerPersona(@PathVariable int id) {
        Optional<Persona> personaOpt = personaService.obtenerPersonaPorId(id);
        if (personaOpt.isPresent()) {
            return ResponseEntity.ok(personaOpt.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/persona")
    public ResponseEntity<Persona> crearPersona(@RequestBody Persona persona) {
        return ResponseEntity.ok(personaService.crearPersona(persona));
    }

    @PutMapping("/persona/{id}")
    public ResponseEntity<Persona> modificarPersona(@PathVariable int id, @RequestBody Persona persona) {

        Optional<Persona> personaOpt = personaService.obtenerPersonaPorId(id);
        if (personaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        persona.setId(id);
        Persona personaActualizado = personaService.modificarPersona(persona);
        return ResponseEntity.ok(personaActualizado);
    }

    @DeleteMapping("/persona/{id}")
    public ResponseEntity<Persona> eliminarPersona(@PathVariable int id) {
        Optional<Persona> personaOpt = personaService.obtenerPersonaPorId(id);
        if (personaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Persona personaEliminada = personaOpt.get();
        personaService.eliminarPersona(id);
        return ResponseEntity.ok(personaEliminada);
    }
}
